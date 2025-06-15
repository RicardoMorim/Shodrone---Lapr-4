package eapli.shodrone.app.user.console.presentation.myProposals;

import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.io.util.Console;

import java.io.*;
import java.net.Socket;

public class AnalyseShowProposalUI extends AbstractUI {
    
    @Override
    protected boolean doShow() {
        // Ask customer representative for the customer VAT number
        System.out.println("=== Analyze Show Proposals ===");
        String customerVat = Console.readLine("Enter Customer VAT Number: ");
        
        if (customerVat == null || customerVat.trim().isEmpty()) {
            System.out.println("Customer VAT is required.");
            return false;
        }
        
        customerVat = customerVat.trim();

        try (Socket socket = new Socket("localhost", 12345);
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {

            // Send request with the entered customer VAT
            out.println("ANALYSE_PROPOSAL;customerVat=" + customerVat);
            String response = in.readLine();

            if (response != null && response.startsWith("PROPOSALS_DATA")) {
                String data = response.replaceFirst("PROPOSALS_DATA\\s*;?", "");
                if ("NONE".equals(data.trim())) {
                    System.out.println("No proposals found for customer VAT: " + customerVat);
                    return false;
                }

                String[] proposals = data.split("\\|");
                System.out.println("\n=== Show Proposals for Customer VAT: " + customerVat + " ===");
                System.out.println("Status: SENT (awaiting customer response)");
                
                // Display proposals
                for (int i = 0; i < proposals.length; i++) {
                    String proposalInfo = proposals[i];
                    String[] fields = proposalInfo.split(";");
                    
                    String id = "", status = "", time = "", duration = "", contractType = "";
                    for (String field : fields) {
                        if (field.startsWith("id=")) id = field.split("=", 2)[1];
                        if (field.startsWith("status=")) status = field.split("=", 2)[1];
                        if (field.startsWith("time=")) time = field.split("=", 2)[1];
                        if (field.startsWith("duration=")) duration = field.split("=", 2)[1];
                        if (field.startsWith("contractType=")) contractType = field.split("=", 2)[1];
                    }
                    
                    System.out.printf("%d. ID: %s | Status: %s | Time: %s | Duration: %s | Contract: %s%n", 
                        i + 1, id, status, time, duration, contractType);
                }

                int option = Console.readInteger("\nSelect proposal to analyze (0 to cancel): ");
                
                if (option == 0 || option > proposals.length) {
                    System.out.println("Operation cancelled or invalid selection.");
                    return false;
                }

                String selectedProposal = proposals[option - 1];
                analyzeSelectedProposal(selectedProposal, customerVat);

            } else if (response != null && response.startsWith("BAD_REQUEST")) {
                System.out.println("Invalid customer VAT number: " + customerVat);
            } else if (response != null && response.startsWith("SERVER_ERROR")) {
                System.out.println("Server error occurred while fetching proposals.");
            } else {
                System.out.println("Unexpected response: " + response);
            }

        } catch (Exception e) {
            System.out.println("Communication error: " + e.getMessage());
        }

        return true;
    }

    private void analyzeSelectedProposal(String proposalData, String customerVat) {
    System.out.println("\n=== Proposal Analysis ===");
    System.out.println("Customer VAT: " + customerVat);
    
    String[] fields = proposalData.split(";");
    String id = "", status = "", time = "", duration = "", contractType = "";
    
   
    for (String field : fields) {
        if (field.startsWith("id=")) {
            id = field.split("=", 2)[1];
        } else if (field.startsWith("status=")) {
            status = field.split("=", 2)[1];
        } else if (field.startsWith("time=")) {
            time = field.split("=", 2)[1];
        } else if (field.startsWith("duration=")) {
            duration = field.split("=", 2)[1];
        } else if (field.startsWith("contractType=")) {
            contractType = field.split("=", 2)[1];
        }
    }
    
    
    System.out.println("Proposal ID: " + id);
    System.out.println("Status: " + status);
    System.out.println("Time: " + time);
    System.out.println("Duration: " + duration);
    System.out.println("Contract Type: " + contractType);
    
    
    generateDownloadLink(id);
    
    Console.readLine("\nPress Enter to continue...");
}


private void generateDownloadLink(String proposalId) {
    try (Socket socket = new Socket("localhost", 12345);
         PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
         BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {

        
        out.println("GENERATE_DOWNLOAD_TOKEN;proposalId=" + proposalId);
        String response = in.readLine();

        if (response != null && response.startsWith("DOWNLOAD_TOKEN")) {
            String token = response.replaceFirst("DOWNLOAD_TOKEN;", "");
            String downloadLink = String.format("http://localhost:8080/api/proposals/%s/pdf?token=%s", 
                                               proposalId, token);
            
            System.out.println("\n=== Download Information ===");
            System.out.println("Download Link: " + downloadLink);
            System.out.println("Note: This link is valid for 30 days");
            
        } else {
            System.out.println("Error generating download link: " + response);
        }

    } catch (Exception e) {
        System.out.println("Error generating download link: " + e.getMessage());
    }
}

    @Override
    public String headline() {
        return "Analyze Show Proposals";
    }
}