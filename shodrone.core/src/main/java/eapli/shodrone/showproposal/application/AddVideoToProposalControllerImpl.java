package eapli.shodrone.showproposal.application;

import eapli.framework.application.UseCaseController;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.showproposal.domain.ShowProposal;
import eapli.shodrone.showproposal.domain.VideoFile;
import eapli.shodrone.showproposal.domain.dto.ShowProposalDTO;
import eapli.shodrone.showproposal.domain.dto.ShowProposalDTOMapper;
import eapli.shodrone.showproposal.repositories.ShowProposalRepository;
import eapli.shodrone.usermanagement.domain.ShodroneRoles;

import java.io.File;
import java.util.Optional;
import java.util.List;
import java.util.ArrayList;

/**
 * Implementation of the AddVideoToProposalController.
 * This controller handles adding video files to show proposals.
 */
@UseCaseController
public class AddVideoToProposalControllerImpl implements AddVideoToProposalController {

    private final AuthorizationService authz = AuthzRegistry.authorizationService();
    private final ShowProposalRepository proposalRepository = PersistenceContext.repositories().showProposals();
    private final ShowProposalDTOMapper dtoMapper = new ShowProposalDTOMapper();
    private final FileStorageService fileStorageService = new FileStorageServiceImpl();

    /**
     * Lists all show proposals.
     *
     * @return an iterable of ShowProposalDTO
     */
    @Override
    public Iterable<ShowProposalDTO> listAllProposals() {
        authz.ensureAuthenticatedUserHasAnyOf(
                ShodroneRoles.CRM_COLLABORATOR, 
                ShodroneRoles.CRM_MANAGER, 
                ShodroneRoles.ADMIN
        );
        
        Iterable<ShowProposal> proposals = proposalRepository.findAll();
        return dtoMapper.toDTOList(proposals);
    }

    /**
     * Lists show proposals that don't have a video yet.
     *
     * @return an iterable of ShowProposalDTO without videos
     */
    @Override
    public Iterable<ShowProposalDTO> listProposalsWithoutVideo() {
        authz.ensureAuthenticatedUserHasAnyOf(
                ShodroneRoles.CRM_COLLABORATOR, 
                ShodroneRoles.CRM_MANAGER, 
                ShodroneRoles.ADMIN
        );
        
        Iterable<ShowProposal> allProposals = proposalRepository.findAll();
        List<ShowProposalDTO> proposalsWithoutVideo = new ArrayList<>();
        
        for (ShowProposal proposal : allProposals) {
            if (!proposal.hasVideo()) {
                proposalsWithoutVideo.add(dtoMapper.toDTO(proposal));
            }
        }
        
        return proposalsWithoutVideo;
    }

    /**
     * Adds a video file to the specified show proposal.
     *
     * @param proposalId the ID of the proposal
     * @param videoFile the video file to add
     * @return the updated ShowProposalDTO
     * @throws IllegalArgumentException if proposal doesn't exist or video is invalid
     * @throws IllegalStateException if user is not authorized
     */
    @Override
    public ShowProposalDTO addVideoToProposal(Long proposalId, File videoFile) {
        authz.ensureAuthenticatedUserHasAnyOf(
                ShodroneRoles.CRM_COLLABORATOR, 
                ShodroneRoles.CRM_MANAGER, 
                ShodroneRoles.ADMIN
        );

        if (proposalId == null) {
            throw new IllegalArgumentException("Proposal ID cannot be null");
        }
        
        if (videoFile == null) {
            throw new IllegalArgumentException("Video file cannot be null");
        }

        // Find the proposal
        Optional<ShowProposal> proposalOpt = proposalRepository.ofIdentity(proposalId);
        if (proposalOpt.isEmpty()) {
            throw new IllegalArgumentException("No proposal found with ID: " + proposalId);
        }

        ShowProposal proposal = proposalOpt.get();

        try {
            // Validate that the file exists
            if (!videoFile.exists()) {
                throw new IllegalArgumentException("Video file does not exist: " + videoFile.getPath());
            }

            if (!videoFile.isFile()) {
                throw new IllegalArgumentException("Path does not point to a file: " + videoFile.getPath());
            }

            // Create VideoFile value object (this will validate format and size)
            String fileName = videoFile.getName();
            Long fileSize = videoFile.length();
            
            // Store the file using the storage service
            String storedFilePath = fileStorageService.storeFile(videoFile, 
                    generateStoredFileName(proposalId, fileName));

            // Create VideoFile with the stored path
            VideoFile storedVideoFile = VideoFile.valueOf(fileName, storedFilePath, fileSize);

            // Add video to proposal
            proposal.addVideo(storedVideoFile);

            // Save the proposal
            proposalRepository.save(proposal);

            // Return updated DTO
            return dtoMapper.toDTO(proposal);

        } catch (IllegalArgumentException e) {
            throw e; // Re-throw validation errors
        } catch (Exception e) {
            throw new IllegalStateException("Failed to add video to proposal: " + e.getMessage(), e);
        }
    }

    /**
     * Generates a unique stored file name for the video.
     *
     * @param proposalId the proposal ID
     * @param originalFileName the original file name
     * @return a unique stored file name
     */
    private String generateStoredFileName(Long proposalId, String originalFileName) {
        return "proposal_" + proposalId + "_videos";
    }
}
