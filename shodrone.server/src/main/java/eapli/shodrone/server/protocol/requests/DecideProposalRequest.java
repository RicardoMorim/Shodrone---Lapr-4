package eapli.shodrone.server.protocol.requests;

import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.showproposal.domain.ShowProposal;
import eapli.shodrone.showproposal.repositories.ShowProposalRepository;

import java.util.Map;
import java.util.Optional;

/**
 * The type Decide proposal request.
 */
public class DecideProposalRequest extends ShodroneProtocolRequest {
    private final Map<String, String> params;

    /**
     * Instantiates a new Decide proposal request.
     *
     * @param params the params
     */
    public DecideProposalRequest(Map<String, String> params) {
        super("DECIDE_PROPOSAL");
        this.params = params;
    }

    @Override
    public String execute() {
        String proposalIdStr = params.get("proposalId");
        String decision = params.get("decision");
        String feedback = params.get("feedback");

        System.out.printf("[SERVER] [DecideProposalRequest] Processing: proposalId=%s, decision=%s, feedback=%s%n", 
            proposalIdStr, decision, feedback);

        if (proposalIdStr == null || proposalIdStr.isBlank()) {
            System.out.println("[SERVER] [DecideProposalRequest] Missing proposalId parameter");
            return buildBadRequest("Missing proposalId parameter");
        }

        if (decision == null || decision.isBlank()) {
            System.out.println("[SERVER] [DecideProposalRequest] Missing decision parameter");
            return buildBadRequest("Missing decision parameter");
        }

        if (!"ACCEPT".equals(decision) && !"REJECT".equals(decision)) {
            System.out.println("[SERVER] [DecideProposalRequest] Invalid decision: " + decision);
            return buildBadRequest("Decision must be ACCEPT or REJECT");
        }

        try {
            Long proposalId = Long.parseLong(proposalIdStr);

            ShowProposalRepository proposalRepository = PersistenceContext.repositories().showProposals();
            Optional<ShowProposal> proposalOpt = proposalRepository.ofIdentity(proposalId);

            if (proposalOpt.isEmpty()) {
                System.out.println("[SERVER] [DecideProposalRequest] Proposal not found: " + proposalId);
                return buildNotFound();
            }

            ShowProposal proposal = proposalOpt.get();

            // Check if proposal is in SENT status
            if (!"SENT".equals(proposal.getStatus().toString())) {
                System.out.println("[SERVER] [DecideProposalRequest] Invalid proposal status: " + proposal.getStatus());
                return buildBadRequest("Proposal must be in SENT status to be decided. Current status: " + proposal.getStatus());
            }

            // Apply the decision
            if ("ACCEPT".equals(decision)) {
                proposal.markShowAccepted();
                System.out.println("[SERVER] [DecideProposalRequest] Proposal " + proposalId + " accepted");
            } else {
                proposal.markShowRejected();
                System.out.println("[SERVER] [DecideProposalRequest] Proposal " + proposalId + " rejected");
            }

            // Save the updated proposal
            proposalRepository.save(proposal);

            // Log feedback if provided
            if (feedback != null && !feedback.isBlank()) {
                System.out.println("[SERVER] [DecideProposalRequest] Customer feedback for proposal " + proposalId + ": " + feedback);
                // Here you could save the feedback to a separate entity if needed
            }

            return "PROPOSAL_DECIDED;proposalId=" + proposalId + ";decision=" + decision + ";status=SUCCESS";

        } catch (NumberFormatException e) {
            System.err.println("[SERVER] [DecideProposalRequest] Invalid proposal ID format: " + proposalIdStr);
            return buildBadRequest("Invalid proposal ID format");
        } catch (IllegalStateException e) {
            System.err.println("[SERVER] [DecideProposalRequest] Business rule violation: " + e.getMessage());
            return buildBadRequest("Business rule violation: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("[SERVER] [DecideProposalRequest] Error deciding proposal " + proposalIdStr + ": " + e.getMessage());
            e.printStackTrace();
            return buildServerError("Error deciding proposal: " + e.getMessage());
        }
    }

    protected String buildBadRequest(String message) {
        return "BAD_REQUEST;message=" + message;
    }

    private String buildNotFound() {
        return "NOT_FOUND;message=Proposal not found";
    }

    protected String buildServerError(String message) {
        return "SERVER_ERROR;message=" + message;
    }
}