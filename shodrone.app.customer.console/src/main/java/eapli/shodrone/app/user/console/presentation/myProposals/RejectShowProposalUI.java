package eapli.shodrone.app.user.console.presentation.myProposals;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;

import java.io.*;
import java.net.Socket;

/**
 * UI for rejecting show proposals via TCP protocol.
 * Implements US371 - Reject Proposal functionality with feedback option.
 */
public class RejectShowProposalUI extends AbstractUI {

    @Override
    protected boolean doShow() {
        System.out.println("=== Reject Show Proposal ===");

        String proposalCode = Console.readLine("Enter Proposal Code (e.g., PROP-123 or just 123): ");

        if (proposalCode == null || proposalCode.trim().isEmpty()) {
            System.out.println("Proposal code is required.");
            return false;
        }

        proposalCode = proposalCode.trim();

        // Extract proposal ID from various formats
        Long proposalId = extractProposalId(proposalCode);
        if (proposalId == null) {
            System.out.println("Invalid proposal code format.");
            return false;
        }

        // Get optional feedback
        System.out.println("\nWould you like to provide feedback for the rejection? (optional)");
        String feedback = Console.readLine("Feedback (press Enter to skip): ");
        if (feedback == null) {
            feedback = "";
        }
        feedback = feedback.trim();

        // Confirm rejection
        System.out.println("\n⚠️  You are about to REJECT proposal " + proposalId);
        if (!feedback.isEmpty()) {
            System.out.println("Feedback: " + feedback);
        }

        boolean confirm = Console.readBoolean("Are you sure you want to reject this proposal? (y/n): ");
        if (!confirm) {
            System.out.println("Operation cancelled.");
            return false;
        }

        try (Socket socket = new Socket("localhost", 12345);
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {

            // Send rejection request with feedback
            String request = String.format("DECIDE_PROPOSAL;proposalId=%d;decision=REJECT;feedback=%s",
                    proposalId, feedback);
            out.println(request);

            String response = in.readLine();

            if (response != null && response.startsWith("PROPOSAL_DECIDED")) {
                handleDecisionResponse(response, "rejected", feedback);
            } else if (response != null && response.startsWith("BAD_REQUEST")) {
                System.out.println("Error: " + extractErrorMessage(response));
            } else if (response != null && response.startsWith("NOT_FOUND")) {
                System.out.println("Error: Proposal not found or not accessible.");
            } else {
                System.out.println("Unexpected response: " + response);
            }

        } catch (Exception e) {
            System.out.println("Communication error: " + e.getMessage());
        }

        return true;
    }

    private Long extractProposalId(String input) {
        // Handle direct number
        if (input.matches("\\d+")) {
            return Long.parseLong(input);
        }

        // Handle PROP-XXX format
        if (input.toUpperCase().startsWith("PROP-")) {
            String numberPart = input.substring(5);
            if (numberPart.matches("\\d+")) {
                return Long.parseLong(numberPart);
            }
        }

        return null;
    }

    private void handleDecisionResponse(String response, String action, String feedback) {
        // Parse response: PROPOSAL_DECIDED;proposalId=123;decision=REJECT;status=SUCCESS
        String[] parts = response.split(";");
        String proposalId = "";
        String decision = "";
        String status = "";

        for (String part : parts) {
            if (part.startsWith("proposalId=")) {
                proposalId = part.substring(11);
            } else if (part.startsWith("decision=")) {
                decision = part.substring(9);
            } else if (part.startsWith("status=")) {
                status = part.substring(7);
            }
        }

        if ("SUCCESS".equals(status)) {
            System.out.println("✅ Success!");
            System.out.println("Proposal " + proposalId + " has been " + action + ".");

            if (!feedback.isEmpty()) {
                System.out.println("Your feedback has been recorded: " + feedback);
            }

            System.out.println("The proposal status has been updated in the system.");
        } else {
            System.out.println("❌ Failed to " + action.substring(0, action.length()-2) + " proposal: " + status);
        }
    }

    private String extractErrorMessage(String response) {
        // Extract error message from BAD_REQUEST response
        int messageIndex = response.indexOf("message=");
        if (messageIndex != -1) {
            return response.substring(messageIndex + 8);
        }
        return "Invalid request";
    }

    @Override
    public String headline() {
        return "Reject Show Proposal";
    }
}