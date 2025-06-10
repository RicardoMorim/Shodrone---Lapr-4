package eapli.backoffice.shodrone.app.backoffice.console.presentation.showproposal;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.SelectWidget;
import eapli.shodrone.showproposal.application.AddVideoToProposalController;
import eapli.shodrone.showproposal.application.AddVideoToProposalControllerImpl;
import eapli.shodrone.showproposal.domain.dto.ShowProposalDTO;

import java.io.File;
import java.util.List;
import java.util.ArrayList;

/**
 * UI for adding video files to show proposals (US315).
 * Allows authorized users to upload simulation videos to existing proposals.
 */
public class AddVideoToProposalUI extends AbstractUI {

    private final AddVideoToProposalController theController = new AddVideoToProposalControllerImpl();    @Override
    protected boolean doShow() {
        try {
            // Step 1: Get all available proposals
            List<ShowProposalDTO> proposals = new ArrayList<>();
            for (ShowProposalDTO dto : theController.listAllProposals()) {
                proposals.add(dto);
            }
            
            if (proposals.isEmpty()) {
                System.out.println("No show proposals available.");
                return false;
            }

            // Step 2: Select a proposal
            ShowProposalDTO selectedProposal = selectProposal(proposals);
            if (selectedProposal == null) {
                System.out.println("No proposal selected. Operation cancelled.");
                return false;
            }

            // Step 3: Display current proposal details and video status
            displayProposalInfo(selectedProposal);

            // Step 4: Get video file path
            String videoFilePath = inputVideoFilePath();
            if (videoFilePath == null) {
                System.out.println("Operation cancelled.");
                return false;
            }            // Step 5: Add video to proposal
            File videoFile = new File(videoFilePath);
            ShowProposalDTO updatedProposal = theController.addVideoToProposal(selectedProposal.id, videoFile);

            if (updatedProposal != null) {
                System.out.println("✓ Video successfully added to proposal #" + selectedProposal.id);
                System.out.println("The video file has been stored and associated with the proposal.");
                return true;
            } else {
                System.out.println("✗ Failed to add video to proposal.");
                return false;
            }        } catch (IllegalArgumentException e) {
            System.out.println("Invalid input: " + e.getMessage());
            return false;
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage());
            return false;
        }
    }

    @Override
    public String headline() {
        return "Add Video to Show Proposal (US315)";
    }

    /**
     * Allows user to select a proposal from the available list.
     *
     * @param proposals list of available proposals
     * @return selected proposal or null if cancelled
     */
    private ShowProposalDTO selectProposal(List<ShowProposalDTO> proposals) {
        System.out.println("\\nAvailable Show Proposals:");
        System.out.println("=========================");

        final SelectWidget<ShowProposalDTO> selector = new SelectWidget<>("Select a proposal:", proposals,
                new ShowProposalPrinter());
        selector.show();
        return selector.selectedElement();
    }

    /**
     * Displays detailed information about the selected proposal.
     *
     * @param proposal the selected proposal
     */
    private void displayProposalInfo(ShowProposalDTO proposal) {
        System.out.println("\\n═══════════════════════════════════════");
        System.out.println("         PROPOSAL DETAILS");
        System.out.println("═══════════════════════════════════════");
        System.out.println("Proposal ID: " + proposal.id);
        System.out.println("Customer: " + proposal.customerName + " (VAT: " + proposal.customerVat + ")");
        System.out.println("Status: " + proposal.status);
        System.out.println("Drone Count: " + proposal.totalDroneCount);
        System.out.println("Show Place: " + proposal.showPlace);
        System.out.println("Show Time: " + proposal.showTime);
        System.out.println("Duration: " + proposal.duration);
        
        if (proposal.hasVideo) {
            System.out.println("\\n⚠  CURRENT VIDEO: " + proposal.videoFileName);
            System.out.println("   Note: Adding a new video will replace the existing one.");
        } else {
            System.out.println("\\n📹 No video currently attached to this proposal.");
        }
        System.out.println("═══════════════════════════════════════\\n");
    }

    /**
     * Prompts user for video file path and validates it.
     *
     * @return valid video file path or null if cancelled
     */
    private String inputVideoFilePath() {
        System.out.println("Video File Requirements:");
        System.out.println("• Maximum size: 500MB");
        System.out.println("• Supported formats: MP4, AVI, MOV");
        System.out.println();

        while (true) {
            String filePath = Console.readLine("Enter the full path to the video file (or 'cancel' to abort):");
            
            if (filePath == null || "cancel".equalsIgnoreCase(filePath.trim())) {
                return null;
            }

            filePath = filePath.trim();
            if (filePath.isEmpty()) {
                System.out.println("Please enter a valid file path.");
                continue;
            }

            // Basic validation
            File file = new File(filePath);
            if (!file.exists()) {
                System.out.println("File does not exist: " + filePath);
                System.out.println("Please check the path and try again.");
                continue;
            }

            if (!file.isFile()) {
                System.out.println("Path does not point to a file: " + filePath);
                continue;
            }

            // Check file extension
            String fileName = file.getName().toLowerCase();
            if (!fileName.endsWith(".mp4") && !fileName.endsWith(".avi") && !fileName.endsWith(".mov")) {
                System.out.println("Unsupported file format. Please use MP4, AVI, or MOV files.");
                continue;
            }

            // Check file size (500MB = 500 * 1024 * 1024 bytes)
            long maxSize = 500L * 1024 * 1024;
            if (file.length() > maxSize) {
                System.out.println("File size too large (" + formatFileSize(file.length()) + 
                                 "). Maximum allowed size is 500MB.");
                continue;
            }

            System.out.println("✓ File validated: " + fileName + " (" + formatFileSize(file.length()) + ")");
            
            // Confirm upload
            boolean confirm = Console.readBoolean("Proceed with uploading this video? (y/n)");
            if (confirm) {
                return filePath;
            }
        }
    }

    /**
     * Formats file size in human-readable format.
     *
     * @param sizeInBytes file size in bytes
     * @return formatted size string
     */
    private String formatFileSize(long sizeInBytes) {
        if (sizeInBytes < 1024) {
            return sizeInBytes + " B";
        } else if (sizeInBytes < 1024 * 1024) {
            return String.format("%.1f KB", sizeInBytes / 1024.0);
        } else {
            return String.format("%.1f MB", sizeInBytes / (1024.0 * 1024.0));
        }
    }
}
