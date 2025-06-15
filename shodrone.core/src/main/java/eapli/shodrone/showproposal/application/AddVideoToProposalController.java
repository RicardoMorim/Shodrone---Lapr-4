package eapli.shodrone.showproposal.application;

import eapli.shodrone.showproposal.domain.dto.ShowProposalDTO;

import java.io.File;

/**
 * Controller interface for adding videos to show proposals.
 */
public interface AddVideoToProposalController {

    /**
     * Lists all show proposals.
     *
     * @return an iterable of ShowProposalDTO
     */
    Iterable<ShowProposalDTO> listAllProposals();

    /**
     * Lists show proposals that don't have a video yet.
     *
     * @return an iterable of ShowProposalDTO without videos
     */
    Iterable<ShowProposalDTO> listProposalsWithoutVideo();

    /**
     * Adds a video file to the specified show proposal.
     *
     * @param proposalId the ID of the proposal
     * @param videoFile  the video file to add
     * @return the updated ShowProposalDTO
     * @throws IllegalArgumentException if proposal doesn't exist or video is invalid
     * @throws IllegalStateException    if user is not authorized
     */
    ShowProposalDTO addVideoToProposal(Long proposalId, File videoFile);
}
