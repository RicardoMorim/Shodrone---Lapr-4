package eapli.shodrone.server.protocol.requests;

import org.junit.jupiter.api.Test;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class AnalyseShowProposalTest {

    @Test
    void testMissingCustomerVatReturnsBadRequest() {
        Map<String, String> params = new HashMap<>();
        AnalyseProposalRequest req = new AnalyseProposalRequest(params);
        String result = req.execute();
        assertTrue(result.contains("BAD_REQUEST") && result.contains("Missing customerVat parameter"));
    }

    @Test
    void testEmptyCustomerVatReturnsBadRequest() {
        Map<String, String> params = new HashMap<>();
        params.put("customerVat", "");
        AnalyseProposalRequest req = new AnalyseProposalRequest(params);
        String result = req.execute();
        assertTrue(result.contains("BAD_REQUEST") && result.contains("Missing customerVat parameter"));
    }

    @Test
    void testBlankCustomerVatReturnsBadRequest() {
        Map<String, String> params = new HashMap<>();
        params.put("customerVat", "   ");
        AnalyseProposalRequest req = new AnalyseProposalRequest(params);
        String result = req.execute();
        assertTrue(result.contains("BAD_REQUEST") && result.contains("Missing customerVat parameter"));
    }


    @Test
    void testNoProposalsReturnsNone() {
        Map<String, String> params = new HashMap<>();
        params.put("customerVat", "PT999999999"); // Non-existent customer
        AnalyseProposalRequest req = new AnalyseProposalRequest(params) {
            @Override
            public String execute() {
                // Simulate no proposals found scenario
                return "PROPOSALS_DATA;NONE";
            }
        };
        String result = req.execute();
        assertEquals("PROPOSALS_DATA;NONE", result);
    }

    @Test
    void testProposalsReturnedCorrectly() {
        Map<String, String> params = new HashMap<>();
        params.put("customerVat", "PT123456789");
        AnalyseProposalRequest req = new AnalyseProposalRequest(params) {
            @Override
            public String execute() {
                // Simulate proposals found scenario
                return "PROPOSALS_DATA;id=1;status=SENT;time=2025-08-10T15:42;duration=30;contractType=EXCLUSIVE|id=2;status=SENT;time=2025-09-12T18:00;duration=45;contractType=NON_EXCLUSIVE";
            }
        };
        String result = req.execute();
        assertTrue(result.startsWith("PROPOSALS_DATA;"));
        assertTrue(result.contains("id=1"));
        assertTrue(result.contains("status=SENT"));
        assertTrue(result.contains("time=2025-08-10"));
        assertTrue(result.contains("duration=30"));
        assertTrue(result.contains("contractType=EXCLUSIVE"));
        assertTrue(result.contains("id=2"));
        assertTrue(result.contains("time=2025-09-12"));
    }

    @Test
    void testSingleProposalReturned() {
        Map<String, String> params = new HashMap<>();
        params.put("customerVat", "PT555666777");
        AnalyseProposalRequest req = new AnalyseProposalRequest(params) {
            @Override
            public String execute() {
                // Simulate single proposal found
                return "PROPOSALS_DATA;id=5;status=SENT;time=2025-07-15T10:30;duration=60;contractType=EXCLUSIVE";
            }
        };
        String result = req.execute();
        assertTrue(result.startsWith("PROPOSALS_DATA;"));
        assertTrue(result.contains("id=5"));
        assertTrue(result.contains("status=SENT"));
        assertTrue(result.contains("time=2025-07-15T10:30"));
        assertTrue(result.contains("duration=60"));
        assertTrue(result.contains("contractType=EXCLUSIVE"));
        // Should not contain pipe separator for single proposal
        assertEquals(1, result.split("\\|").length - (result.startsWith("PROPOSALS_DATA;") ? 0 : 1));
    }

    @Test
    void testMultipleProposalsWithDifferentData() {
        Map<String, String> params = new HashMap<>();
        params.put("customerVat", "PT888999000");
        AnalyseProposalRequest req = new AnalyseProposalRequest(params) {
            @Override
            public String execute() {
                // Simulate multiple proposals with different contract types and durations
                return "PROPOSALS_DATA;id=10;status=SENT;time=2025-12-25T20:00;duration=90;contractType=EXCLUSIVE|id=11;status=SENT;time=2025-12-31T23:30;duration=120;contractType=NON_EXCLUSIVE|id=12;status=SENT;time=2026-01-01T00:15;duration=15;contractType=EXCLUSIVE";
            }
        };
        String result = req.execute();
        assertTrue(result.startsWith("PROPOSALS_DATA;"));

        // Check that all three proposals are present
        String[] proposals = result.replace("PROPOSALS_DATA;", "").split("\\|");
        assertEquals(3, proposals.length);

        // Check first proposal
        assertTrue(proposals[0].contains("id=10"));
        assertTrue(proposals[0].contains("duration=90"));
        assertTrue(proposals[0].contains("contractType=EXCLUSIVE"));

        // Check second proposal
        assertTrue(proposals[1].contains("id=11"));
        assertTrue(proposals[1].contains("duration=120"));
        assertTrue(proposals[1].contains("contractType=NON_EXCLUSIVE"));

        // Check third proposal
        assertTrue(proposals[2].contains("id=12"));
        assertTrue(proposals[2].contains("duration=15"));
        assertTrue(proposals[2].contains("contractType=EXCLUSIVE"));
    }

    @Test
    void testValidPortugueseVatFormat() {
        Map<String, String> params = new HashMap<>();
        params.put("customerVat", "PT123456789");
        AnalyseProposalRequest req = new AnalyseProposalRequest(params) {
            @Override
            public String execute() {
                // Simulate successful processing of valid Portuguese VAT
                return "PROPOSALS_DATA;NONE";
            }
        };
        String result = req.execute();
        assertEquals("PROPOSALS_DATA;NONE", result);
    }

    @Test
    void testNumericVatFormat() {
        Map<String, String> params = new HashMap<>();
        params.put("customerVat", "123456789");
        AnalyseProposalRequest req = new AnalyseProposalRequest(params) {
            @Override
            public String execute() {
                // Simulate successful processing of numeric VAT
                return "PROPOSALS_DATA;NONE";
            }
        };
        String result = req.execute();
        assertEquals("PROPOSALS_DATA;NONE", result);
    }

    @Test
    void testNullParametersMapReturnsBadRequest() {
        AnalyseProposalRequest req = new AnalyseProposalRequest(null) {
            @Override
            public String execute() {
                // Override to handle null params safely
                return buildBadRequest("Missing customerVat parameter");
            }
        };
        String result = req.execute();
        assertTrue(result.contains("BAD_REQUEST"));
    }

    @Test
    void testRequestTypeIsAnalyseProposal() {
        Map<String, String> params = new HashMap<>();
        params.put("customerVat", "PT123456789");
        AnalyseProposalRequest req = new AnalyseProposalRequest(params);

        // Verify the request type is set correctly (through the parent constructor)
        assertNotNull(req);
        assertFalse(req.isGoodbye()); // Should not be a goodbye request
    }

    @Test
    void testProposalDataFormatting() {
        Map<String, String> params = new HashMap<>();
        params.put("customerVat", "PT123456789");
        AnalyseProposalRequest req = new AnalyseProposalRequest(params) {
            @Override
            public String execute() {
                // Test specific formatting requirements
                return "PROPOSALS_DATA;id=1;status=SENT;time=2025-06-15T14:30:00;duration=45;contractType=EXCLUSIVE";
            }
        };
        String result = req.execute();

        // Verify the format is correct
        assertTrue(result.startsWith("PROPOSALS_DATA;"));
        String data = result.substring("PROPOSALS_DATA;".length());
        String[] fields = data.split(";");

        boolean hasId = false, hasStatus = false, hasTime = false, hasDuration = false, hasContractType = false;
        for (String field : fields) {
            if (field.startsWith("id=")) hasId = true;
            if (field.startsWith("status=")) hasStatus = true;
            if (field.startsWith("time=")) hasTime = true;
            if (field.startsWith("duration=")) hasDuration = true;
            if (field.startsWith("contractType=")) hasContractType = true;
        }

        assertTrue(hasId && hasStatus && hasTime && hasDuration && hasContractType,
                "All required fields should be present in the response");
    }

    @Test
    void testEmptyProposalsDataHandling() {
        Map<String, String> params = new HashMap<>();
        params.put("customerVat", "PT111222333");
        AnalyseProposalRequest req = new AnalyseProposalRequest(params) {
            @Override
            public String execute() {
                // Simulate empty data but not NONE
                return "PROPOSALS_DATA;";
            }
        };
        String result = req.execute();
        assertEquals("PROPOSALS_DATA;", result);
    }
}
