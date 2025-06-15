package eapli.shodrone.server.presentation;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;
import eapli.shodrone.server.protocol.ShodroneProtocolMessageParser;

import java.io.*;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;

/**
 * Enhanced Shodrone Server:
 * - Port 12345: Original TCP server with protocol parsing (PRESERVED)
 * - Port 8080: HTTP REST API + Media serving
 */
public class ShodroneServer {
    private final int tcpPort;
    private final int httpPort;
    private HttpServer httpServer;
    private volatile boolean running = true;

    // Original constructor for backward compatibility
    public ShodroneServer(int port) {
        this.tcpPort = port;
        this.httpPort = 8080; // Default HTTP port
    }

    // New constructor for dual-port configuration
    public ShodroneServer(int tcpPort, int httpPort) {
        this.tcpPort = tcpPort;
        this.httpPort = httpPort;
    }

    public void start() {
        System.out.println("=".repeat(60));
        System.out.println("🚀 STARTING ENHANCED SHODRONE SERVER");
        System.out.println("=".repeat(60));
        
        // Start original TCP server
        startTcpServer();
        
        // Start new HTTP server with REST API
        startHttpServer();
        
        System.out.println("✅ Both servers are running!");
        System.out.println("📱 TCP (Customer App Protocol): localhost:" + tcpPort);
        System.out.println("🌐 HTTP (REST API + Media): http://localhost:" + httpPort);
        System.out.println("=".repeat(60));
    }

    private void startTcpServer() {
        // Run original TCP server in background thread
        new Thread(() -> {
            try (ServerSocket serverSocket = new ServerSocket(tcpPort)) {
                System.out.println("[TCP] Customer App Server started on port " + tcpPort);
                
                while (running) {
                    try {
                        Socket clientSocket = serverSocket.accept();
                        System.out.println("[TCP] Client connected: " + clientSocket.getInetAddress() + ":" + clientSocket.getPort());
                        new ClientHandler(clientSocket).start();
                    } catch (IOException e) {
                        if (running) {
                            System.err.println("[TCP] Accept error: " + e.getMessage());
                        }
                    }
                }
            } catch (IOException e) {
                System.err.println("[TCP] Server error: " + e.getMessage());
            }
        }, "TCP-Server").start();
    }

    private void startHttpServer() {
        // Run HTTP server in background thread  
        new Thread(() -> {
            try {
                httpServer = HttpServer.create(new InetSocketAddress(httpPort), 0);
                
                // REST API endpoints
                httpServer.createContext("/api/login", new LoginHandler());
                httpServer.createContext("/api/request", new GenericRequestHandler());
                
                // Simple test endpoint
                httpServer.createContext("/api/test", new TestHandler());
                
                // Media serving endpoints
                httpServer.createContext("/api/proposals", new MediaHandler());
                
                // Health check endpoint
                httpServer.createContext("/health", new HealthHandler());
                
                httpServer.setExecutor(null);
                httpServer.start();
                
                System.out.printf("🌐 [HTTP] Started on port %d%n", httpPort);
                System.out.println("🌐 [HTTP] Available endpoints:");
                System.out.println("   POST /api/login - User authentication");
                System.out.println("   POST /api/request - Generic protocol requests");
                System.out.println("   GET  /api/test - Simple test endpoint");
                System.out.println("   GET  /api/proposals/{id}/video - Video serving");
                System.out.println("   GET  /api/proposals/{id}/pdf - PDF serving");
                System.out.println("   GET  /health - Health check");
                System.out.println("🌐 [HTTP] Test with: curl http://localhost:" + httpPort + "/api/test");
                
            } catch (IOException e) {
                System.err.printf("🌐 [HTTP] Failed to start: %s%n", e.getMessage());
            }
        }, "HTTP-Server").start();
    }

    public void stop() {
        running = false;
        if (httpServer != null) {
            httpServer.stop(0);
            System.out.println("🛑 HTTP server stopped");
        }
        System.out.println("🛑 TCP server stopping...");
    }

    // Simple test handler to verify CORS
    static class TestHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String method = exchange.getRequestMethod();
            System.out.println("🧪 [TEST] " + method + " request received");
            
            if ("OPTIONS".equals(method)) {
                // Handle CORS preflight
                exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
                exchange.getResponseHeaders().set("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
                exchange.getResponseHeaders().set("Access-Control-Allow-Headers", "Content-Type, Authorization");
                exchange.sendResponseHeaders(200, 0);
                exchange.getResponseBody().close();
                System.out.println("🧪 [TEST] CORS preflight handled");
                return;
            }
            
            String response = """
                {
                    "message": "Test endpoint working!",
                    "method": "%s",
                    "timestamp": "%s"
                }""".formatted(method, java.time.Instant.now());
            
            exchange.getResponseHeaders().set("Content-Type", "application/json");
            exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
            
            byte[] responseBytes = response.getBytes();
            exchange.sendResponseHeaders(200, responseBytes.length);
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(responseBytes);
            }
            
            System.out.println("🧪 [TEST] Response sent successfully");
        }
    }

    // PRESERVED: Original ClientHandler with your protocol logic
    private static class ClientHandler extends Thread {
        private final Socket socket;

        public ClientHandler(Socket socket) {
            this.socket = socket;
        }

        @Override
        public void run() {
            try (
                    BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                    PrintWriter out = new PrintWriter(socket.getOutputStream(), true)
            ) {
                String request;
                while ((request = in.readLine()) != null) {
                    System.out.println("[TCP] Received request: " + request);
                    String response = processRequest(request);
                    System.out.println("[TCP] Sending response: " + response);
                    out.println(response);
                    if ("EXIT".equalsIgnoreCase(request.trim())) {
                        System.out.println("[TCP] Client requested exit: " + socket.getInetAddress() + ":" + socket.getPort());
                        break;
                    }
                }
            } catch (IOException e) {
                System.err.println("[TCP] Client error: " + e.getMessage());
            } finally {
                try {
                    socket.close();
                    System.out.println("[TCP] Client disconnected: " + socket.getInetAddress() + ":" + socket.getPort());
                } catch (IOException e) {
                    // Ignore
                }
            }
        }

        private String processRequest(String request) {
            var parser = new ShodroneProtocolMessageParser();
            var protocolRequest = parser.parse(request);
            System.out.println("[TCP] Processing request: " + request);
            String result = protocolRequest.execute();
            System.out.println("[TCP] Processed result: " + result);
            return result;
        }
    }

    // PRESERVED: Original main method signature
    public static void main(String[] args) {
        int port = 12345; // Or read from args/config
        new ShodroneServer(port).start();
    }
}