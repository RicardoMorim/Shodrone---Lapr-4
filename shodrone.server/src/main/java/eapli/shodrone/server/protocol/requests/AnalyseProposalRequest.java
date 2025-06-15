package eapli.shodrone.server.protocol.requests;

import eapli.shodrone.showproposal.application.ListProposalsController;
import eapli.shodrone.showproposal.application.ListProposalsControllerImpl;
import eapli.shodrone.showproposal.domain.ShowProposal;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * The type Analyse proposal request.
 */
public class AnalyseProposalRequest extends ShodroneProtocolRequest {
    /**
     * The Params.
     */
    public final Map<String, String> params;

    /**
     * Instantiates a new Analyse proposal request.
     *
     * @param params the params
     */
    public AnalyseProposalRequest(Map<String, String> params) {
        super("ANALYSE_PROPOSAL");
        this.params = params;
    }

    @Override
    public String execute() {
        String customerVat = params.get("customerVat");
        if (customerVat == null || customerVat.isBlank()) {
            System.out.println("[SERVER] [AnalyseProposalRequest] Missing customerVat parameter");
            return buildBadRequest("Missing customerVat parameter");
        }
        
        try {
            System.out.println("[SERVER] [AnalyseProposalRequest] Fetching SENT proposals for customer VAT: " + customerVat);
            ListProposalsController controller = new ListProposalsControllerImpl();
            List<ShowProposal> proposals = controller.getProposalsForUser(customerVat);
            System.out.println("[SERVER] [AnalyseProposalRequest] Fetched " + proposals.size() + " SENT proposal(s) for customer VAT: " + customerVat);

            if (proposals.isEmpty()) {
                return "PROPOSALS_DATA;NONE";
            }

            // Return only the required fields: id, status, time, duration, contractType
            String result = proposals.stream()
                    .map((ShowProposal proposal) -> String.format(
                "id=%d;status=%s;time=%s;duration=%s;contractType=%s",
                        proposal.getId(),
                        proposal.getStatus(),
                        proposal.getShowTime(),
                        proposal.getDuration(),
                        proposal.getExclusivityContract()
        ))
        .collect(Collectors.joining("|"));
            return "PROPOSALS_DATA;" + result;

        } catch (IllegalArgumentException e) {
            System.err.println("[SERVER] [AnalyseProposalRequest] Invalid VAT format: " + customerVat + " - " + e.getMessage());
            return buildBadRequest("Invalid VAT format: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("[SERVER] [wAnalyseProposalRequest] Error fetching proposals for VAT " + customerVat + ": " + e.getMessage());
            e.printStackTrace();
            return buildServerError("Error fetching proposals: " + e.getMessage());
        }
    }
}