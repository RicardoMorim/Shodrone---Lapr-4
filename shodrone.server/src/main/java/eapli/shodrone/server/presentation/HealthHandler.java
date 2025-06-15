package eapli.shodrone.server.presentation;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.IOException;

import static eapli.shodrone.server.presentation.Utils.*;

/**
 * The type Health handler.
 */
class HealthHandler implements HttpHandler {
    @Override
    public void handle(HttpExchange exchange) throws IOException {
        // Handle CORS preflight
        if ("OPTIONS".equals(exchange.getRequestMethod())) {
            handleCors(exchange);
            return;
        }

        String response = """
                {
                    "status": "healthy",
                    "server": "shodrone",
                    "timestamp": "%s"
                }""".formatted(java.time.Instant.now());

        sendJsonResponse(exchange, 200, response);
    }
}