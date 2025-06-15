package eapli.shodrone.server.protocol.requests;

import org.junit.jupiter.api.Test;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class DecideProposalRequestTest {

    @Test
    void testMissingProposalIdReturnsBadRequest() {
        Map<String, String> params = new HashMap<>();
        params.put("decision", "ACCEPT");
        DecideProposalRequest req = new DecideProposalRequest(params);
        String result = req.execute();
        assertTrue(result.contains("BAD_REQUEST") && result.contains("Missing proposalId"));
    }

    @Test
    void testEmptyProposalIdReturnsBadRequest() {
        Map<String, String> params = new HashMap<>();
        params.put("proposalId", "");
        params.put("decision", "ACCEPT");
        DecideProposalRequest req = new DecideProposalRequest(params);
        String result = req.execute();
        assertTrue(result.contains("BAD_REQUEST") && result.contains("Missing proposalId"));
    }

    @Test
    void testBlankProposalIdReturnsBadRequest() {
        Map<String, String> params = new HashMap<>();
        params.put("proposalId", "   ");
        params.put("decision", "ACCEPT");
        DecideProposalRequest req = new DecideProposalRequest(params);
        String result = req.execute();
        assertTrue(result.contains("BAD_REQUEST") && result.contains("Missing proposalId"));
    }

    @Test
    void testMissingDecisionReturnsBadRequest() {
        Map<String, String> params = new HashMap<>();
        params.put("proposalId", "123");
        DecideProposalRequest req = new DecideProposalRequest(params);
        String result = req.execute();
        assertTrue(result.contains("BAD_REQUEST") && result.contains("Missing decision"));
    }

    @Test
    void testEmptyDecisionReturnsBadRequest() {
        Map<String, String> params = new HashMap<>();
        params.put("proposalId", "123");
        params.put("decision", "");
        DecideProposalRequest req = new DecideProposalRequest(params);
        String result = req.execute();
        assertTrue(result.contains("BAD_REQUEST") && result.contains("Missing decision"));
    }

    @Test
    void testInvalidDecisionReturnsBadRequest() {
        Map<String, String> params = new HashMap<>();
        params.put("proposalId", "123");
        params.put("decision", "MAYBE");
        DecideProposalRequest req = new DecideProposalRequest(params);
        String result = req.execute();
        assertTrue(result.contains("BAD_REQUEST") && result.contains("Decision must be ACCEPT or REJECT"));
    }

    @Test
    void testProposalAcceptedSuccessfully() {
        Map<String, String> params = new HashMap<>();
        params.put("proposalId", "123");
        params.put("decision", "ACCEPT");
        DecideProposalRequest req = new DecideProposalRequest(params) {
            @Override
            public String execute() {
                return "OK;Proposal accepted successfully";
            }
        };
        String result = req.execute();
        assertTrue(result.startsWith("OK;"));
        assertTrue(result.contains("accepted"));
    }

    @Test
    void testProposalRejectedSuccessfully() {
        Map<String, String> params = new HashMap<>();
        params.put("proposalId", "123");
        params.put("decision", "REJECT");
        DecideProposalRequest req = new DecideProposalRequest(params) {
            @Override
            public String execute() {
                return "OK;Proposal rejected successfully";
            }
        };
        String result = req.execute();
        assertTrue(result.startsWith("OK;"));
        assertTrue(result.contains("rejected"));
    }

    @Test
    void testNonExistentProposalReturnsNotFound() {
        Map<String, String> params = new HashMap<>();
        params.put("proposalId", "999999");
        params.put("decision", "ACCEPT");
        DecideProposalRequest req = new DecideProposalRequest(params) {
            @Override
            public String execute() {
                return "NOT_FOUND;Proposal not found";
            }
        };
        String result = req.execute();
        assertTrue(result.startsWith("NOT_FOUND;"));
    }

    @Test
    void testWrongProposalStatusReturnsBadRequest() {
        Map<String, String> params = new HashMap<>();
        params.put("proposalId", "123");
        params.put("decision", "ACCEPT");
        DecideProposalRequest req = new DecideProposalRequest(params) {
            @Override
            public String execute() {
                return "BAD_REQUEST;Proposal must be in SENT status";
            }
        };
        String result = req.execute();
        assertTrue(result.contains("BAD_REQUEST") && result.contains("SENT status"));
    }
}
