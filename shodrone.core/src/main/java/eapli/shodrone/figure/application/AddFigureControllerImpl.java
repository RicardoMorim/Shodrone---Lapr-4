package eapli.shodrone.figure.application;

import eapli.framework.application.UseCaseController;
import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.shodrone.customer.domain.Customer;
import eapli.shodrone.customer.domain.VATNumber;
import eapli.shodrone.customer.repositories.CustomerRepositoryInterface;
import eapli.shodrone.figureanalysisdslplugin.domain.DSLValidationResult;
import eapli.shodrone.figureanalysisdslplugin.domain.ValidationError;
import eapli.shodrone.figureanalysisdslplugin.domain.ValidationWarning;
import eapli.shodrone.figureanalysisdslplugin.services.DSLAnalyzerFacade;
import eapli.shodrone.figureanalysisdslplugin.services.DSLAnalyzerFacadeImpl;
import eapli.shodrone.figure.domain.DTO.FigureDTO;
import eapli.shodrone.figure.domain.DTO.FigureDTOMapper;
import eapli.shodrone.figure.domain.*;
import eapli.shodrone.figure.repositories.FigureLibrary;
import eapli.shodrone.figurecategory.domain.CategoryCode;
import eapli.shodrone.figurecategory.domain.FigureCategory;
import eapli.shodrone.figurecategory.repositories.FigureCategoryRepository;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.shodroneusermanagement.domain.ShodroneUser;
import eapli.shodrone.shodroneusermanagement.repositories.ShodroneUserRepository;
import eapli.shodrone.usermanagement.domain.ShodroneRoles;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashSet;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * The type Add figure controller.
 */
@UseCaseController
public class AddFigureControllerImpl implements AddFigureController {

    private static final Logger LOGGER = LoggerFactory.getLogger(AddFigureControllerImpl.class);

    private final AuthorizationService authz = AuthzRegistry.authorizationService();
    private final FigureDTOMapper figureDTOMapper = new FigureDTOMapper();
    private final DSLAnalyzerFacade dslAnalyzer = new DSLAnalyzerFacadeImpl();

    @Override
    public FigureDTO addFigure(String codeStr, String descriptionStr, String categoryCodeStr, Set<String> keywordStrs,
                               String dslCodeStr, String dslVersionStr, FigureType figureType,
                               boolean isPublic, String exclusiveToCustomerVatStr)
            throws IntegrityViolationException, IllegalArgumentException, ConcurrencyException {

        LOGGER.debug("Starting addFigure with DSL validation for code: {}", codeStr);

        // Validate DSL BEFORE creating the figure
        validateDSLCode(dslCodeStr, dslVersionStr);

        // Continue with existing figure creation logic...
        LOGGER.debug("Checking user authorization");
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.SHOW_DESIGNER, ShodroneRoles.ADMIN);

        LOGGER.debug("Getting logged-in user with permissions");
        SystemUser currentUser = authz.loggedinUserWithPermissions(ShodroneRoles.SHOW_DESIGNER, ShodroneRoles.ADMIN)
                .orElseThrow(() -> new IllegalStateException("No authenticated user found for designer operations."));
        LOGGER.debug("Found current user: {}", currentUser.username());

        FigureCode figureCode = FigureCode.valueOf(codeStr);
        Figure savedFigure;
        ShodroneUser designer;
        Customer exclusiveCustomer = null;

        LOGGER.debug("Creating transactional context");
        final TransactionalContext txCtx = PersistenceContext.repositories().newTransactionalContext();
        try {
            LOGGER.debug("Beginning transaction");
            txCtx.beginTransaction();

            // Get ALL repositories that will be used for DB operations WITHIN the transaction
            ShodroneUserRepository shodroneUserRepoInTx = PersistenceContext.repositories().shodroneUsers(txCtx);
            CustomerRepositoryInterface customerRepoInTx = PersistenceContext.repositories().customers(txCtx);
            FigureLibrary figureRepoInTx = PersistenceContext.repositories().figures(txCtx);

            LOGGER.debug("Finding ShodroneUser for username: {} (within transaction)", currentUser.username());
            designer = shodroneUserRepoInTx.findByUsername(currentUser.username())
                    .orElseThrow(() -> new IllegalStateException("Designer profile not found for current user: " + currentUser.username()));
            LOGGER.debug("Found designer: {}", designer);

            LOGGER.debug("Checking if figure code {} already exists (within transaction)", figureCode);
            if (figureRepoInTx.findByCode(figureCode).isPresent()) { // USE THE TRANSACTIONAL REPO
                LOGGER.warn("Figure with code {} already exists. This will cause the transaction to rollback.", figureCode);
                throw new IntegrityViolationException("Figure with code " + figureCode + " already exists.");
            }
            LOGGER.debug("Figure code is unique (checked within transaction)");

            if (!isPublic) {
                LOGGER.debug("Processing non-public figure, checking customer VAT: {}", exclusiveToCustomerVatStr);
                if (exclusiveToCustomerVatStr == null || exclusiveToCustomerVatStr.isBlank()) {
                    LOGGER.debug("Customer VAT missing for exclusive figure");
                    throw new IllegalArgumentException("Customer VAT must be provided for exclusive figures.");
                }
                VATNumber customerVat = VATNumber.valueOf(exclusiveToCustomerVatStr);
                LOGGER.debug("Looking up customer with VAT: {} (within transaction)", customerVat);
                exclusiveCustomer = customerRepoInTx.findByVATNumber(customerVat)
                        .orElseThrow(() -> new NoSuchElementException("Customer with VAT " + customerVat + " not found."));
                LOGGER.debug("Found customer: {}", exclusiveCustomer);
            }

            LOGGER.debug("Processing keywords, count: {}", keywordStrs != null ? keywordStrs.size() : 0);
            Set<Keyword> keywords = new HashSet<>();
            if (keywordStrs != null) {
                keywords = keywordStrs.stream().map(Keyword::valueOf).collect(Collectors.toSet());
                LOGGER.debug("Processed {} keywords", keywords.size());
            }

            LOGGER.debug("Creating figure builder");
            FigureBuilder figureBuilder = new FigureBuilder();

            FigureCategoryRepository figureCategoryRepoInTx = PersistenceContext.repositories().figureCategories(txCtx);
            CategoryCode catCode = CategoryCode.valueOf(categoryCodeStr);
            FigureCategory selectedFigureCategory = figureCategoryRepoInTx.findByCode(catCode)
                    .orElseThrow(() -> new IllegalArgumentException("Figure Category with code " + categoryCodeStr + " not found."));

            // Check if selectedFigureCategory is ACTIVE (optional, but good practice)
            if (selectedFigureCategory.status() != eapli.shodrone.figurecategory.domain.CategoryStatus.ACTIVE) {
                throw new IllegalArgumentException("Selected Figure Category '" + selectedFigureCategory.name() + "' is not active.");
            }

            LOGGER.debug("Setting basic properties on builder");
            figureBuilder.withCode(figureCode)
                    .withDescription(descriptionStr)
                    .withFigureCategory(selectedFigureCategory)
                    .withKeywords(keywords)
                    .withDslCode(dslCodeStr)
                    .withDslVersion(dslVersionStr)
                    .withType(figureType)
                    .designedBy(designer); // designer is now fetched within transaction

            if (isPublic) {
                LOGGER.debug("Setting figure as public");
                figureBuilder.forPublicUse();
            } else {
                LOGGER.debug("Setting figure as exclusive to customer: {}", exclusiveCustomer);
                figureBuilder.exclusiveTo(exclusiveCustomer);
            }

            LOGGER.debug("Building figure object");
            Figure newFigure = figureBuilder.build();
            LOGGER.debug("Figure built successfully: {}", newFigure);

            LOGGER.debug("Saving figure to repository");
            savedFigure = figureRepoInTx.save(newFigure);
            LOGGER.debug("Figure saved successfully with ID: {}", savedFigure.identity());

            LOGGER.debug("Committing transaction");
            txCtx.commit();
            LOGGER.debug("Transaction committed successfully");

        } catch (final IntegrityViolationException | ConcurrencyException e) {
            LOGGER.error("Persistence error (Integrity/Concurrency) while saving figure: {}", e.getMessage(), e);
            if (txCtx.isActive()) {
                LOGGER.debug("Rolling back transaction due to known persistence error");
                txCtx.rollback();
            }
            throw e;
        } catch (final DataIntegrityViolationException e) {
            LOGGER.error("Persistence error (DataIntegrity - Spring) while saving figure: {}", e.getMessage(), e);
            if (txCtx.isActive()) {
                LOGGER.debug("Rolling back transaction due to Spring DataIntegrityViolationException");
                txCtx.rollback();
            }
            throw new IntegrityViolationException("Persistence error while saving figure: " + e.getMessage(), e);
        } catch (final RuntimeException e) {
            LOGGER.error("Runtime error during figure addition: {}", e.getMessage(), e);
            if (txCtx.isActive()) {
                LOGGER.debug("Rolling back transaction due to runtime error");
                txCtx.rollback();
            }
            throw e;
        } catch (final Exception e) {
            LOGGER.error("Unexpected error during figure addition: {}", e.getMessage(), e);
            if (txCtx.isActive()) {
                LOGGER.debug("Rolling back transaction due to unexpected error");
                txCtx.rollback();
            }
            throw new RuntimeException("An unexpected error occurred during figure addition: " + e.getMessage(), e);
        }

        LOGGER.debug("Converting figure to DTO");
        FigureDTO dto = figureDTOMapper.toDTO(savedFigure);
        LOGGER.debug("AddFigure completed successfully for figure code: {}", codeStr);

        return dto;
    }

    @Override
    public FigureDTO addFigureFromFile(String codeStr, String descriptionStr, String categoryCodeStr, Set<String> keywordStrs,
                                       String dslFilePath, String dslVersionStr, FigureType figureType,
                                       boolean isPublic, String exclusiveToCustomerVatStr)
            throws IntegrityViolationException, IllegalArgumentException, ConcurrencyException {

        LOGGER.debug("Loading DSL code from file: {}", dslFilePath);

        // Read DSL code from file
        String dslCodeStr;
        try {
            dslCodeStr = Files.readString(Paths.get(dslFilePath), StandardCharsets.UTF_8);
            LOGGER.debug("Successfully loaded {} characters from DSL file", dslCodeStr.length());
        } catch (IOException e) {
            LOGGER.error("Failed to read DSL file: {}", dslFilePath, e);
            throw new IllegalArgumentException("Cannot read DSL file: " + dslFilePath + ". " + e.getMessage());
        }

        // Delegate to regular addFigure method (which includes DSL validation)
        return addFigure(codeStr, descriptionStr, categoryCodeStr, keywordStrs,
                dslCodeStr, dslVersionStr, figureType, isPublic, exclusiveToCustomerVatStr);
    }

    /**
     * Validates DSL code before figure creation.
     */
    private void validateDSLCode(String dslCode, String dslVersion) {
        // Only debug logging allowed in controller for development/debugging
        LOGGER.debug("Validating DSL code with version: {}", dslVersion);

        try {
            DSLValidationResult validationResult = dslAnalyzer.validateSyntax(dslCode);

            if (!validationResult.isValid()) {
                // NO user-facing logging here - just debug
                LOGGER.debug("DSL validation failed with {} errors and {} warnings",
                        validationResult.getErrors().size(),
                        validationResult.getWarnings().size());

                // Build error message for exception (UI will display this)
                StringBuilder errorMsg = new StringBuilder("DSL validation failed:\n");

                for (ValidationError error : validationResult.getErrors()) {
                    errorMsg.append(String.format("  Line %d:%d - %s (%s)\n",
                            error.getLine(), error.getColumn(),
                            error.getMessage(), error.getErrorType()));
                }

                if (!validationResult.getWarnings().isEmpty()) {
                    errorMsg.append("Warnings:\n");
                    for (ValidationWarning warning : validationResult.getWarnings()) {
                        errorMsg.append(String.format("  Line %d:%d - %s\n",
                                warning.getLine(), warning.getColumn(),
                                warning.getMessage()));
                    }
                }

                // Just throw - let UI handle all user communication
                throw new IllegalArgumentException(errorMsg.toString());
            }

            LOGGER.debug("DSL validation successful");

        } catch (IllegalArgumentException e) {
            // No logging here - just re-throw for UI to handle
            throw e;
        } catch (Exception e) {
            // Only log unexpected technical errors for debugging
            LOGGER.error("Technical error during DSL validation: {}", e.getMessage(), e);
            throw new IllegalArgumentException("DSL validation failed due to internal error: " + e.getMessage());
        }
    }
}
