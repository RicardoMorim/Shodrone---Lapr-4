package eapli.shodrone.server.protocol.requests;

import eapli.shodrone.server.protocol.ShodroneProtocolMessageParser;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * The type Shodrone protocol message parser test.
 */
public class ShodroneProtocolMessageParserTest {

    private final ShodroneProtocolMessageParser parser = new ShodroneProtocolMessageParser();


    /**
     * Test parse unknown request.
     */
// Test parsing an unknown command
    @Test
    void testParseUnknownRequest() {
        String input = "SOME_UNKNOWN_COMMAND;foo=bar";
        ShodroneProtocolRequest req = parser.parse(input);
        assertTrue(req instanceof UnknownRequest);
    }

    /**
     * Test parse empty input.
     */
// Test parsing an empty input
    @Test
    void testParseEmptyInput() {
        String input = "";
        ShodroneProtocolRequest req = parser.parse(input);
        assertTrue(req instanceof UnknownRequest);
    }

    /**
     * Test parse check shows dates request.
     */
// Test parsing a valid CHECK_SHOWS_DATES request with a parameter
    @Test
    void testParseCheckShowsDatesRequest() {
        String input = "CHECK_SHOWS_DATES;username=alice";
        ShodroneProtocolRequest req = parser.parse(input);
        assertTrue(req instanceof CheckShowsDatesRequest);
        CheckShowsDatesRequest showsReq = (CheckShowsDatesRequest) req;
        assertEquals("alice", showsReq.params.get("username"));
    }

    /**
     * Test parse check shows dates request with no params.
     */
// Test parsing a CHECK_SHOWS_DATES request with no parameters
    @Test
    void testParseCheckShowsDatesRequestWithNoParams() {
        String input = "CHECK_SHOWS_DATES";
        ShodroneProtocolRequest req = parser.parse(input);
        assertTrue(req instanceof CheckShowsDatesRequest);
        CheckShowsDatesRequest showsReq = (CheckShowsDatesRequest) req;
        assertTrue(showsReq.params.isEmpty());
    }

}