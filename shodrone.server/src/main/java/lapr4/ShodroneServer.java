package lapr4;

import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.domain.model.PlainTextEncoder;
import eapli.framework.infrastructure.authz.domain.model.Username;
import eapli.shodrone.infraestructure.authz.AuthenticationCredentialHandler;
import eapli.shodrone.infraestructure.authz.CredentialHandler;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.usermanagement.domain.ShodronePasswordPolicy;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class ShodroneServer {
    private static final int PORT = 9090;

    public static void main(String[] args) {
        // Configure AuthzRegistry before accepting connections
        AuthzRegistry.configure(
                PersistenceContext.repositories().users(),
                new ShodronePasswordPolicy(),
                new PlainTextEncoder()
        );



        System.out.println("Shodrone Server started on port " + PORT);
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            while (true) {
                Socket clientSocket = serverSocket.accept();
                new Thread(new ClientHandler(clientSocket)).start();
            }
        } catch (IOException e) {
            System.err.println("Server error: " + e.getMessage());
        }
    }
}

class ClientHandler implements Runnable {
    private final Socket socket;

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try (ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
             ObjectInputStream in = new ObjectInputStream(socket.getInputStream())) {

            Object request = in.readObject();
            if (request instanceof String) {
                String reqStr = (String) request;
                if (reqStr.contains("\"action\":\"AUTHENTICATE\"")) {
                    String username = extractJsonField(reqStr, "customerId");
                    String password = extractJsonField(reqStr, "password");

                    System.out.println("[AUTH] Received username: " + username);
                    System.out.println("[AUTH] Received password: " + password);

                    if (username.isEmpty() || password.isEmpty()) {
                        out.writeObject("FAIL");
                        return;
                    }

                    CredentialHandler credentialHandler = new AuthenticationCredentialHandler();

                    boolean authenticated = credentialHandler.authenticated(username, password, null);
                    System.out.println("[AUTH] Authentication result for user '" + username + "': " + authenticated);

                    if (authenticated) {
                        out.writeObject("OK");
                    } else {
                        out.writeObject("FAIL");
                    }
                } else {
                    out.writeObject("FAIL");
                }
            } else {
                out.writeObject("FAIL");
            }
        } catch (Exception e) {
            System.err.println("Client handler error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private String extractJsonField(String json, String field) {
        String pattern = "\"" + field + "\":\"";
        int start = json.indexOf(pattern);
        if (start == -1) return "";
        start += pattern.length();
        int end = json.indexOf("\"", start);

        String value = end == -1 ? "" : json.substring(start, end);
        System.out.printf("Extracting field: %s with data: %s. Result: %s\n", field, json, value);
        return value;
    }

    private boolean authenticate(String username, String password) {
        var authService = AuthzRegistry.authenticationService();
        var result = authService.authenticate(username, password);
        return result.isPresent();
    }
}