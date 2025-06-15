package eapli.shodrone.server.protocol.requests;

import org.junit.jupiter.api.Test;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * The type Get show info request test.
 */
class GetShowInfoRequestTest {

    /**
     * Test execute with valid show id.
     */
    @Test
    void testExecuteWithValidShowId() {
        Map<String, String> params = new HashMap<>();
        params.put("showId", "1"); // Use a valid show ID present in your test DB
        GetShowInfoRequest request = new GetShowInfoRequest(params);

        String response = request.execute();

        assertNotNull(response);
        assertTrue(response.startsWith("SHOW_INFO;") || response.contains("date="));
    }

    /**
     * Test execute with missing show id.
     */
    @Test
    void testExecuteWithMissingShowId() {
        Map<String, String> params = new HashMap<>();
        GetShowInfoRequest request = new GetShowInfoRequest(params);

        String response = request.execute();

        assertTrue(response.contains("BAD_REQUEST") || response.contains("Missing showId"));
    }

    /**
     * Test execute with nonexistent show id.
     */
    @Test
    void testExecuteWithNonexistentShowId() {
        Map<String, String> params = new HashMap<>();
        params.put("showId", "999999"); // Use a non-existent show ID
        GetShowInfoRequest request = new GetShowInfoRequest(params);

        String response = request.execute();

        assertTrue(response.contains("SHOW_NOT_FOUND") || response.contains("not found"));
    }
}