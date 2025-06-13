package eapli.shodrone.showproposal.application;

import eapli.framework.application.UseCaseController;
import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.shodrone.drone.domain.DroneModel;
import eapli.shodrone.drone.repositories.DroneInventory;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.showproposal.domain.CreatedBy;
import eapli.shodrone.showproposal.domain.ShowProposal;
import eapli.shodrone.showproposal.domain.dto.ShowProposalCreationDTO;
import eapli.shodrone.showproposal.domain.dto.ShowProposalDTO;
import eapli.shodrone.showproposal.domain.dto.ShowProposalDTOMapper;
import eapli.shodrone.showproposal.repositories.ShowProposalRepository;
import eapli.shodrone.showrequest.domain.*;
import eapli.shodrone.showrequest.domain.DTO.ShowRequestDTO;
import eapli.shodrone.showrequest.domain.DTO.ShowRequestDTOMapper;
import eapli.shodrone.showrequest.repositories.ShowRequestRepository;
import eapli.shodrone.usermanagement.domain.ShodroneRoles;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Implementation of CreateShowProposalController for US310.
 * Enhanced to support custom field values when creating proposals.
 * Updated to remove TotalDroneCount dependency and use dynamic calculation.
 *
 * @UseCaseController annotation indicates this is an application service
 */
@UseCaseController
public class CreateShowProposalControllerImpl implements CreateShowProposalController {

    private static final Logger LOGGER = LoggerFactory.getLogger(CreateShowProposalControllerImpl.class);

    private final AuthorizationService authzRegistry = AuthzRegistry.authorizationService();
    private final ShowRequestRepository showRequestRepository = PersistenceContext.repositories().showRequests();
    private final ShowProposalRepository showProposalRepository = PersistenceContext.repositories().showProposals();
    private final DroneInventory droneRepository = PersistenceContext.repositories().drone();
    private final ShowRequestDTOMapper showRequestMapper = new ShowRequestDTOMapper();
    private final ShowProposalDTOMapper showProposalMapper = new ShowProposalDTOMapper();

    @Override
    public Iterable<ShowRequestDTO> listEligibleShowRequests() {
        LOGGER.debug("Listing eligible show requests for proposal creation");

        ensureUserHasPermission();

        try {
            List<ShowRequestDTO> eligibleRequests = new ArrayList<>();

            // Find all show requests in eligible status
            Iterable<ShowRequest> allRequests = showRequestRepository.findAll();

            for (ShowRequest request : allRequests) {
                if (isShowRequestEligible(request)) {
                    ShowRequestDTO dto = showRequestMapper.toDTO(request);
                    eligibleRequests.add(dto);
                }
            }

            LOGGER.info("Found {} eligible show requests", eligibleRequests.size());
            return eligibleRequests;

        } catch (Exception e) {
            LOGGER.error("Error listing eligible show requests", e);
            throw new RuntimeException("Failed to retrieve eligible show requests", e);
        }
    }

    @Override
    public ShowProposalDTO createShowProposal(Long showRequestId, CreatedBy createdBy, ShowProposalCreationDTO proposalData) {
        LOGGER.info("Creating show proposal with custom data for request ID: {} by user: {}", showRequestId, createdBy.value());

        ensureUserHasPermission();
        validateInputs(showRequestId, createdBy);

        TransactionalContext txCtx = PersistenceContext.repositories().newTransactionalContext();
        boolean committed = false;

        try {
            txCtx.beginTransaction();

            // Fetch and validate show request
            ShowRequest showRequest = findAndValidateShowRequest(showRequestId, txCtx);

            // Create new proposal with custom values
            ShowProposal proposal = createProposalWithCustomValues(showRequest, createdBy, proposalData);

            // Initialize drone models based on the original request's drone count
            initializeDroneModels(proposal, showRequest, txCtx);

            // Save the proposal
            ShowProposalRepository proposalRepo = PersistenceContext.repositories().showProposals(txCtx);
            ShowProposal savedProposal = proposalRepo.save(proposal);

            // Update show request status to SUBMITTED
            showRequest.markProposalCreated();
            ShowRequestRepository requestRepo = PersistenceContext.repositories().showRequests(txCtx);
            requestRepo.save(showRequest);

            ShowProposalDTO dto = showProposalMapper.toDTO(savedProposal);

            txCtx.commit();
            committed = true;

            LOGGER.info("Successfully created proposal with ID: {} for request: {} with {} total drones",
                    savedProposal.identity(), showRequestId, savedProposal.getTotalDroneCount());

            return dto;

        } catch (ConcurrencyException e) {
            LOGGER.error("Concurrency error creating proposal for request: {}", showRequestId, e);
            throw new RuntimeException("Proposal creation failed due to concurrent modification", e);
        } catch (IntegrityViolationException e) {
            LOGGER.error("Integrity violation creating proposal for request: {}", showRequestId, e);
            throw new IntegrityViolationException("Proposal already exists for this show request", e);
        } catch (Exception e) {
            LOGGER.error("Unexpected error creating proposal for request: {}", showRequestId, e);
            throw new RuntimeException("Failed to create show proposal", e);
        } finally {
            if (!committed && txCtx.isActive()) {
                try {
                    txCtx.rollback();
                    LOGGER.debug("Transaction rolled back for request: {}", showRequestId);
                } catch (Exception rollbackException) {
                    LOGGER.warn("Error during rollback for request: {}", showRequestId, rollbackException);
                }
            }
            try {
                txCtx.close();
            } catch (Exception e) {
                LOGGER.warn("Error closing transaction context", e);
            }
        }
    }

    @Override
    public ShowProposalDTO createShowProposalFromRequest(Long showRequestId, CreatedBy createdBy) {
        LOGGER.info("Creating show proposal from request data for request ID: {} by user: {}", showRequestId, createdBy.value());

        ensureUserHasPermission();
        validateInputs(showRequestId, createdBy);

        TransactionalContext txCtx = PersistenceContext.repositories().newTransactionalContext();
        boolean committed = false;

        try {
            txCtx.beginTransaction();

            // Fetch and validate show request
            ShowRequest showRequest = findAndValidateShowRequest(showRequestId, txCtx);

            // Create new proposal using request data
            ShowProposal proposal = new ShowProposal(showRequest, createdBy);

            // Initialize drone models based on the original request's drone count
            initializeDroneModels(proposal, showRequest, txCtx);

            // Save the proposal
            ShowProposalRepository proposalRepo = PersistenceContext.repositories().showProposals(txCtx);
            ShowProposal savedProposal = proposalRepo.save(proposal);

            // Update show request status
            showRequest.markProposalCreated();
            ShowRequestRepository requestRepo = PersistenceContext.repositories().showRequests(txCtx);
            requestRepo.save(showRequest);

            ShowProposalDTO dto = showProposalMapper.toDTO(savedProposal);

            txCtx.commit();
            committed = true;

            LOGGER.info("Successfully created proposal with ID: {} from request: {} with {} total drones",
                    savedProposal.identity(), showRequestId, savedProposal.getTotalDroneCount());

            return dto;

        } catch (Exception e) {
            LOGGER.error("Error creating proposal from request: {}", showRequestId, e);
            throw new RuntimeException("Failed to create show proposal from request", e);
        } finally {
            if (!committed && txCtx.isActive()) {
                try {
                    txCtx.rollback();
                } catch (Exception rollbackException) {
                    LOGGER.warn("Error during rollback for request: {}", showRequestId, rollbackException);
                }
            }
            try {
                txCtx.close();
            } catch (Exception e) {
                LOGGER.warn("Error closing transaction context", e);
            }
        }
    }

    @Override
    public boolean validateShowRequestEligibility(Long showRequestId) {
        LOGGER.debug("Validating eligibility for show request ID: {}", showRequestId);

        try {
            Optional<ShowRequest> requestOpt = showRequestRepository.ofIdentity(showRequestId);
            return requestOpt.map(this::isShowRequestEligible).orElse(false);
        } catch (Exception e) {
            LOGGER.error("Error validating show request eligibility: {}", showRequestId, e);
            return false;
        }
    }

    @Override
    public ShowRequestDTO getShowRequestDetails(Long showRequestId) {
        LOGGER.debug("Getting show request details for ID: {}", showRequestId);

        ensureUserHasPermission();

        try {
            Optional<ShowRequest> requestOpt = showRequestRepository.ofIdentity(showRequestId);
            return requestOpt.map(showRequestMapper::toDTO).orElse(null);
        } catch (Exception e) {
            LOGGER.error("Error getting show request details: {}", showRequestId, e);
            throw new RuntimeException("Failed to retrieve show request details", e);
        }
    }

    private void initializeDroneModels(ShowProposal proposal, ShowRequest originalRequest, TransactionalContext txCtx) {
        try {
            DroneInventory droneRepo = PersistenceContext.repositories().drone(txCtx);
            List<DroneModel> availableModels = new ArrayList<>();
            droneRepo.findAllAvailableModels().forEach(availableModels::add);

            if (!availableModels.isEmpty()) {
                int requestedCount = originalRequest.getRequestedDroneCount().value();
                DroneModel primaryModel = availableModels.get(0);

                int availableFromPrimary = droneRepo.countActiveDronesByModel(primaryModel);
                int fromPrimary = Math.min(requestedCount, availableFromPrimary);

                if (fromPrimary > 0) {
                    proposal.addDroneModel(primaryModel, fromPrimary);
                    LOGGER.debug("Added {} drones of model {} to proposal", fromPrimary, primaryModel.identity());
                }

                int remaining = requestedCount - fromPrimary;
                if (remaining > 0 && availableModels.size() > 1) {
                    for (int i = 1; i < availableModels.size() && remaining > 0; i++) {
                        DroneModel additionalModel = availableModels.get(i);
                        int additionalAvailable = droneRepo.countActiveDronesByModel(additionalModel);
                        int additionalToUse = Math.min(remaining, additionalAvailable);

                        if (additionalToUse > 0) {
                            proposal.addDroneModel(additionalModel, additionalToUse);
                            remaining -= additionalToUse;
                            LOGGER.debug("Added {} drones of model {} to proposal", additionalToUse, additionalModel.identity());
                        }
                    }
                }

                if (remaining > 0) {
                    LOGGER.warn("Could not allocate all requested drones. Missing: {} drones", remaining);
                }
            } else {
                LOGGER.warn("No drone models available for proposal initialization");
            }
        } catch (Exception e) {
            LOGGER.warn("Error initializing drone models for proposal: {}", e.getMessage());
        }
    }

    private ShowProposal createProposalWithCustomValues(ShowRequest originalRequest, CreatedBy createdBy,
                                                        ShowProposalCreationDTO proposalData) {

        Place customPlace = Place.valueOf(
                proposalData.getPlace().street(),
                proposalData.getPlace().city(),
                proposalData.getPlace().zipCode(),
                proposalData.getPlace().country()
        );

        Time customTime = Time.valueOf(proposalData.getShowDateTime());
        Duration customDuration = Duration.valueOf(proposalData.getDurationMinutes());
        ShowDescription customDescription = ShowDescription.valueOf(proposalData.getShowDescription());
        ExclusivityRequirements customExclusivity = ExclusivityRequirements.valueOf(proposalData.getExclusivityRequirements());

        return new ShowProposal(
                originalRequest,
                createdBy,
                customPlace,
                customTime,
                customDuration,
                customDescription,
                customExclusivity
        );
    }

    private void ensureUserHasPermission() {
        authzRegistry.ensureAuthenticatedUserHasAnyOf(
                ShodroneRoles.CRM_COLLABORATOR,
                ShodroneRoles.ADMIN
        );
    }

    private void validateInputs(Long showRequestId, CreatedBy createdBy) {
        if (showRequestId == null || showRequestId <= 0) {
            throw new IllegalArgumentException("Show request ID must be positive");
        }
        if (createdBy == null) {
            throw new IllegalArgumentException("Created by cannot be null");
        }
    }

    private ShowRequest findAndValidateShowRequest(Long showRequestId, TransactionalContext txCtx) {
        ShowRequestRepository requestRepo = PersistenceContext.repositories().showRequests(txCtx);
        Optional<ShowRequest> requestOpt = requestRepo.ofIdentity(showRequestId);

        if (requestOpt.isEmpty()) {
            throw new IllegalArgumentException("Show request not found with ID: " + showRequestId);
        }

        ShowRequest showRequest = requestOpt.get();

        if (!isShowRequestEligible(showRequest)) {
            throw new IllegalStateException(
                    "Show request is not eligible for proposal creation. Status: " + showRequest.getStatus()
            );
        }

        ShowProposalRepository proposalRepo = PersistenceContext.repositories().showProposals(txCtx);
        if (proposalRepo.existsByShowRequestId(showRequestId)) {
            throw new IntegrityViolationException("Proposal already exists for show request ID: " + showRequestId);
        }

        return showRequest;
    }

    private boolean isShowRequestEligible(ShowRequest request) {
        if (request == null) {
            return false;
        }

        RequestStatus status = request.getStatus();
        boolean hasValidStatus = status == RequestStatus.PENDING;

        if (!hasValidStatus) {
            return false;
        }

        return !showProposalRepository.existsByShowRequestId(request.identity());
    }
}