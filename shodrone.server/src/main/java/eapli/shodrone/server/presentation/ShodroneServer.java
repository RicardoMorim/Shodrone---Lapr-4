package eapli.shodrone.server.presentation;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class ShodroneServer {
    private final int port;

    public ShodroneServer(int port) {
        this.port = port;
    }

    public void start() {
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("[SERVER] Customer App Server started on port " + port);
            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("[SERVER] Client connected: " + clientSocket.getInetAddress() + ":" + clientSocket.getPort());
                new ClientHandler(clientSocket).start();
            }
        } catch (IOException e) {
            System.err.println("[SERVER] Server error: " + e.getMessage());
        }
    }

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
            var parser = new eapli.shodrone.server.protocol.ShodroneProtocolMessageParser();
            var protocolRequest = parser.parse(request);
            System.out.println("[SERVER] Processing request: " + request);
            String result = protocolRequest.execute();
            System.out.println("[SERVER] Processed result: " + result);
            return result;
        }

    }

    public static void main(String[] args) {
        int port = 12345; // Or read from args/config
        new ShodroneServer(port).start();
    }
}