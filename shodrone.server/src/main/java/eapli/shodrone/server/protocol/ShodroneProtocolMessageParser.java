package eapli.shodrone.server.protocol;

import eapli.shodrone.server.protocol.requests.*;

import java.util.HashMap;
import java.util.Map;

/**
 * The type Shodrone protocol message parser.
 */
public class ShodroneProtocolMessageParser {

    /**
     * Parse shodrone protocol request.
     *
     * @param inputLine the input line
     * @return the shodrone protocol request
     */
    public ShodroneProtocolRequest parse(String inputLine) {
        if (inputLine == null || inputLine.trim().isEmpty()) {
            return new UnknownRequest(inputLine);
        }

        String[] parts = inputLine.split(";", 2);
        String command = parts[0].trim().toUpperCase();
        Map<String, String> params = new HashMap<>();

        if (parts.length > 1) {
            String[] paramPairs = parts[1].split(";");
            for (String pair : paramPairs) {
                String[] kv = pair.split("=", 2);
                if (kv.length == 2) {
                    params.put(kv[0].trim(), kv[1].trim());
                }
            }
        }

        switch (command) {
            case "LOGIN":
                return new LoginRequest(params);
            case "ANALYSE_PROPOSAL":
                return new AnalyseProposalRequest(params);
            case "DECIDE_PROPOSAL":
                return new DecideProposalRequest(params);
            case "CHECK_SHOWS_DATES":
                return new CheckShowsDatesRequest(params);
            case "GET_SHOW_INFO":
                return new GetShowInfoRequest(params);
            default:
                // fall through
        }
        return new UnknownRequest(inputLine);
    }
}