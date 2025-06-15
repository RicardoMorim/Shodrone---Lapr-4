package eapli.shodrone.server.presentation;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.server.protocol.ShodroneProtocolMessageParser;
import eapli.shodrone.showproposal.domain.GeneratedProposalDocument;
import eapli.shodrone.showproposal.domain.ShowProposal;
import eapli.shodrone.showproposal.domain.VideoFile;
import eapli.shodrone.showproposal.repositories.GeneratedProposalDocumentRepository;
import eapli.shodrone.showproposal.repositories.ShowProposalRepository;

import java.io.*;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Optional;

/**
 * Enhanced Shodrone Server:
 * - Port 12345: Original TCP server with protocol parsing (PRESERVED)
 * - Port 8080: New HTTP server for video and PDF serving (ADDED)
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
        
        // Start original TCP server (preserved functionality)
        startTcpServer();
        
        // Start new HTTP server (added functionality)
        startHttpServer();
        
        System.out.println("✅ Both servers are running!");
        System.out.println("📱 TCP (Customer App Protocol): localhost:" + tcpPort);
        System.out.println("🎬 HTTP (Media Serving): localhost:" + httpPort);
        System.out.println("=".repeat(60));
    }

    private void startTcpServer() {
        // Run original TCP server in background thread
        new Thread(() -> {
            try (ServerSocket serverSocket = new ServerSocket(tcpPort)) {
                System.out.println("[SERVER] Customer App Server started on port " + tcpPort);
                
                while (running) {
                    try {
                        Socket clientSocket = serverSocket.accept();
                        System.out.println("[SERVER] Client connected: " + clientSocket.getInetAddress() + ":" + clientSocket.getPort());
                        new ClientHandler(clientSocket).start();
                    } catch (IOException e) {
                        if (running) {
                            System.err.println("[SERVER] Accept error: " + e.getMessage());
                        }
                    }
                }
            } catch (IOException e) {
                System.err.println("[SERVER] Server error: " + e.getMessage());
            }
        }, "TCP-Server").start();
    }

    private void startHttpServer() {
        // Run HTTP server in background thread  
        new Thread(() -> {
            try {
                httpServer = HttpServer.create(new InetSocketAddress(httpPort), 0);
                
                // Media serving endpoints
                httpServer.createContext("/api/proposals", new MediaHandler());
                
                // Health check endpoint
                httpServer.createContext("/health", new HealthHandler());
                
                httpServer.setExecutor(null);
                httpServer.start();
                
                System.out.printf("🎬 [HTTP SERVER] Started on port %d%n", httpPort);
                System.out.println("🎬 [HTTP SERVER] Serving videos and PDFs...");
                
            } catch (IOException e) {
                System.err.printf("🎬 [HTTP SERVER] Failed to start: %s%n", e.getMessage());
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
                    System.out.println("[SERVER] Received request: " + request);
                    String response = processRequest(request);
                    System.out.println("[SERVER] Sending response: " + response);
                    out.println(response);
                    if ("EXIT".equalsIgnoreCase(request.trim())) {
                        System.out.println("[SERVER] Client requested exit: " + socket.getInetAddress() + ":" + socket.getPort());
                        break;
                    }
                }
            } catch (IOException e) {
                System.err.println("[SERVER] Client error: " + e.getMessage());
            } finally {
                try {
                    socket.close();
                    System.out.println("[SERVER] Client disconnected: " + socket.getInetAddress() + ":" + socket.getPort());
                } catch (IOException e) {
                    // Ignore
                }
            }
        }

        private String processRequest(String request) {
            var parser = new ShodroneProtocolMessageParser();
            var protocolRequest = parser.parse(request);
            System.out.println("[SERVER] Processing request: " + request);
            String result = protocolRequest.execute();
            System.out.println("[SERVER] Processed result: " + result);
            return result;
        }
    }


    // NEW: Health check handler
    static class HealthHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String response = "Server is healthy";
            exchange.sendResponseHeaders(200, response.length());
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(response.getBytes());
            }
        }
    }

    // PRESERVED: Original main method signature
    public static void main(String[] args) {
        int port = 12345; // Or read from args/config
        new ShodroneServer(port).start();
    }
}