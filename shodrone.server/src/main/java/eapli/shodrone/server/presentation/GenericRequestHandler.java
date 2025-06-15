package eapli.shodrone.server.presentation;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.IOException;
import java.util.Map;

import static eapli.shodrone.server.presentation.Utils.*;

/**
 * The type Generic request handler.
 */
class GenericRequestHandler implements HttpHandler {
    @Override
    public void handle(HttpExchange exchange) throws IOException {
        // Handle CORS preflight
        if ("OPTIONS".equals(exchange.getRequestMethod())) {
            handleCors(exchange);
            return;
        }

        if (!"POST".equals(exchange.getRequestMethod())) {
            sendJsonError(exchange, 405, "Method not allowed");
            return;
        }

        try {
            String requestBody = readRequestBody(exchange);
            System.out.println("🌐 [REQUEST] Body: " + requestBody);

            Map<String, String> requestData = parseSimpleJson(requestBody);
            String command = requestData.get("command");

            if (command == null) {
                sendJsonError(exchange, 400, "Missing command");
                return;
            }

            // Build protocol request
            StringBuilder protocolRequest = new StringBuilder(command);

            // Add parameters if they exist
            for (Map.Entry<String, String> entry : requestData.entrySet()) {
                if (!"command".equals(entry.getKey())) {
                    protocolRequest.append(";").append(entry.getKey()).append("=").append(entry.getValue());
                }
            }

            String protocolResponse = processProtocolRequest(protocolRequest.toString());

            String jsonResponse = String.format("""
                    {
                        "success": true,
                        "command": "%s",
                        "response": "%s"
                    }""", command, protocolResponse.replace("\"", "\\\""));

            sendJsonResponse(exchange, 200, jsonResponse);
            System.out.println("🌐 [REQUEST] Processed: " + command);

        } catch (Exception e) {
            System.err.println("🌐 [REQUEST] Error: " + e.getMessage());
            sendJsonError(exchange, 500, "Internal server error");
        }
    }
}