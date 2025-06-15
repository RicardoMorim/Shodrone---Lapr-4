package eapli.shodrone.server.protocol;

import eapli.shodrone.server.protocol.requests.AnalyseProposalRequest;
import eapli.shodrone.server.protocol.requests.ShodroneProtocolRequest;
import eapli.shodrone.server.protocol.requests.UnknownRequest;
import eapli.shodrone.server.protocol.requests.CheckShowsDatesRequest;
import eapli.shodrone.server.protocol.requests.LoginRequest;

import java.util.HashMap;
import java.util.Map;

public class ShodroneProtocolMessageParser {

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
            case "ACCEPT_PROPOSAL":
                // return new AcceptProposalRequest(params);
                break;
            case "REJECT_PROPOSAL":
                // return new RejectProposalRequest(params);
                break;
            case "CHECK_SHOWS_DATES":
                return new CheckShowsDatesRequest(params);
            case "GET_SHOW_INFO":
                // return new GetShowInfoRequest(params);
                break;
            default:
                // fall through
        }
        return new UnknownRequest(inputLine);
    }
}