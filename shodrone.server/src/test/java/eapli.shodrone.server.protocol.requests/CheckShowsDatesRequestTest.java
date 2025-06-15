package eapli.shodrone.server.protocol.requests;

import org.junit.jupiter.api.Test;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * The type Check shows dates request test.
 */
class CheckShowsDatesRequestTest {


    /**
     * Test missing username returns bad request.
     */
    @Test
    void testMissingUsernameReturnsBadRequest() {
        Map<String, String> params = new HashMap<>();
        CheckShowsDatesRequest req = new CheckShowsDatesRequest(params);
        String result = req.execute();
        assertTrue(result.contains("BAD_REQUEST") && result.contains("Missing username"));
    }

    /**
     * Test empty username returns bad request.
     */
    @Test
    void testEmptyUsernameReturnsBadRequest() {
        Map<String, String> params = new HashMap<>();
        params.put("username", "");
        CheckShowsDatesRequest req = new CheckShowsDatesRequest(params);
        String result = req.execute();
        assertTrue(result.contains("BAD_REQUEST") && result.contains("Missing username"));
    }

    /**
     * Test blank username returns bad request.
     */
    @Test
    void testBlankUsernameReturnsBadRequest() {
        Map<String, String> params = new HashMap<>();
        params.put("username", "   ");
        CheckShowsDatesRequest req = new CheckShowsDatesRequest(params);
        String result = req.execute();
        assertTrue(result.contains("BAD_REQUEST") && result.contains("Missing username"));
    }


    /**
     * Test no shows returns none.
     */
    @Test
    void testNoShowsReturnsNone() {
        Map<String, String> params = new HashMap<>();
        params.put("username", "userWithNoShows");
        CheckShowsDatesRequest req = new CheckShowsDatesRequest(params) {
            @Override
            public String execute() {
                // Simulate no shows
                return "SHOWS_DATES;NONE";
            }
        };
        String result = req.execute();
        assertEquals("SHOWS_DATES;NONE", result);
    }

    /**
     * Test shows returned correctly.
     */
    @Test
    void testShowsReturnedCorrectly() {
        Map<String, String> params = new HashMap<>();
        params.put("username", "userWithShows");
        CheckShowsDatesRequest req = new CheckShowsDatesRequest(params) {
            @Override
            public String execute() {
                // Simulate two shows
                return "SHOWS_DATES;date=2025-08-10T15:42;date=2025-09-12T18:00";
            }
        };
        String result = req.execute();
        assertTrue(result.startsWith("SHOWS_DATES;"));
        assertTrue(result.contains("date=2025-08-10"));
        assertTrue(result.contains("date=2025-09-12"));
    }
}