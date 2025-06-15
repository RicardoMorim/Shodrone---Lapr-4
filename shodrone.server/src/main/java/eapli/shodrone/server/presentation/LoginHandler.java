package eapli.shodrone.server.presentation;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.IOException;
import java.util.Map;

import static eapli.shodrone.server.presentation.Utils.*;

/**
 * The type Login handler.
 */
class LoginHandler implements HttpHandler {

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        String method = exchange.getRequestMethod();
        String origin = exchange.getRequestHeaders().getFirst("Origin");

        System.out.println("🌐 [LOGIN] " + method + " request from origin: " + origin);

        // Handle CORS preflight
        if ("OPTIONS".equals(method)) {
            System.out.println("🌐 [LOGIN] Handling CORS preflight request");
            handleCors(exchange);
            return;
        }

        if (!"POST".equals(method)) {
            System.out.println("🌐 [LOGIN] Method not allowed: " + method);
            sendJsonError(exchange, 405, "Method not allowed");
            return;
        }

        try {
            String requestBody = readRequestBody(exchange);
            System.out.println("🌐 [LOGIN] Request body: " + requestBody);

            Map<String, String> loginData = parseSimpleJson(requestBody);
            String username = loginData.get("username");
            String password = loginData.get("password");

            if (username == null || password == null) {
                System.out.println("🌐 [LOGIN] Missing credentials");
                sendJsonError(exchange, 400, "Missing username or password");
                return;
            }

            // Use existing protocol
            String protocolRequest = String.format("LOGIN;username=%s;password=%s", username, password);
            System.out.println("🌐 [LOGIN] Protocol request: " + protocolRequest);

            String protocolResponse = processProtocolRequest(protocolRequest);
            System.out.println("🌐 [LOGIN] Protocol response: " + protocolResponse);

            // Convert protocol response to JSON
            if (protocolResponse.startsWith("LOGIN_SUCCESS")) {
                String jsonResponse = String.format("""
                        {
                            "success": true,
                            "message": "Login successful",
                            "username": "%s"
                        }""", username);
                sendJsonResponse(exchange, 200, jsonResponse);
                System.out.println("🌐 [LOGIN] ✅ Success for user: " + username);
            } else if (protocolResponse.startsWith("LOGIN_FAILED")) {
                String jsonResponse = """
                        {
                            "success": false,
                            "error": "Invalid username or password"
                        }""";
                sendJsonResponse(exchange, 401, jsonResponse);
                System.out.println("🌐 [LOGIN] ❌ Failed for user: " + username);
            } else {
                String jsonResponse = """
                        {
                            "success": false,
                            "error": "Authentication error"
                        }""";
                sendJsonResponse(exchange, 500, jsonResponse);
                System.out.println("🌐 [LOGIN] ⚠️ Unexpected response: " + protocolResponse);
            }

        } catch (Exception e) {
            System.err.println("🌐 [LOGIN] 💥 Error: " + e.getMessage());
            e.printStackTrace();
            sendJsonError(exchange, 500, "Internal server error");
        }
    }
}