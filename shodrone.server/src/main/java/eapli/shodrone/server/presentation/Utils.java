package eapli.shodrone.server.presentation;

import com.google.gson.GsonBuilder;
import com.sun.net.httpserver.HttpExchange;
import eapli.shodrone.server.protocol.ShodroneProtocolMessageParser;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

public class Utils {

    public static String processProtocolRequest(String request) {
        var parser = new ShodroneProtocolMessageParser();
        var protocolRequest = parser.parse(request);
        return protocolRequest.execute();
    }

    public static String readRequestBody(HttpExchange exchange) throws IOException {
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(exchange.getRequestBody(), StandardCharsets.UTF_8))) {
            StringBuilder body = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                body.append(line);
            }
            return body.toString();
        }
    }

    public static Map<String, String> parseSimpleJson(String json) {
        Map<String, String> result = new HashMap<>();

        // Simple JSON parsing for basic key-value pairs
        json = json.trim().replaceAll("[{}]", "");
        String[] pairs = json.split(",");

        for (String pair : pairs) {
            String[] keyValue = pair.split(":");
            if (keyValue.length == 2) {
                String key = keyValue[0].trim().replaceAll("\"", "");
                String value = keyValue[1].trim().replaceAll("\"", "");
                result.put(key, value);
            }
        }

        return result;
    }

    public static void handleCors(HttpExchange exchange) throws IOException {
        // Set CORS headers for preflight OPTIONS request
        exchange.getResponseHeaders().set("Content-Type", "application/json");
        exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
        exchange.getResponseHeaders().set("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
        exchange.getResponseHeaders().set("Access-Control-Allow-Headers", "Content-Type, Authorization, X-Requested-With");
        exchange.getResponseHeaders().set("Access-Control-Allow-Credentials", "true");
        exchange.getResponseHeaders().set("Access-Control-Max-Age", "3600");

        // Send empty response for OPTIONS request
        exchange.sendResponseHeaders(200, 0);
        exchange.getResponseBody().close();
    }

    public static String toJson(Object object) {
        return new GsonBuilder().setPrettyPrinting().create().toJson(object);
    }

    public static void sendJsonResponse(HttpExchange exchange, int statusCode, String jsonResponse) throws IOException {
        // Set CORS headers for all responses
        exchange.getResponseHeaders().set("Content-Type", "application/json");
        exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
        exchange.getResponseHeaders().set("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
        exchange.getResponseHeaders().set("Access-Control-Allow-Headers", "Content-Type, Authorization");

        byte[] responseBytes = jsonResponse.getBytes(StandardCharsets.UTF_8);
        exchange.sendResponseHeaders(statusCode, responseBytes.length);
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(responseBytes);
        }
    }

    public static void sendJsonError(HttpExchange exchange, int statusCode, String errorMessage) throws IOException {
        String jsonError = String.format("""
            {
                "success": false,
                "error": "%s",
                "status": %d
            }""", errorMessage, statusCode);
        sendJsonResponse(exchange, statusCode, jsonError);
    }
}