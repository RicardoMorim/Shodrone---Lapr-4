package lapr4;

import java.util.Scanner;

public class CustomerApp {

    private static final String SERVER_HOST = "localhost";
    private static final int SERVER_PORT = 9090;

    public static void main(final String[] args) {
        new CustomerApp().run();
    }

    public void run() {
        System.out.println("Welcome to Shodrone Customer App (Network Mode)");
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your customer representative ID: ");
        String customerId = scanner.nextLine(); // Accept as String

        System.out.print("Enter your password: ");
        String password = scanner.nextLine();

        SocketClient client = new SocketClient(SERVER_HOST, SERVER_PORT);

        try {
            if (authenticate(client, customerId, password)) {
                new MainMenu(client, customerId, scanner).mainLoop();
            } else {
                System.out.println("Authentication failed. Please check your credentials.");
            }
        } finally {
            client.close();
        }
    }

    private boolean authenticate(SocketClient client, String customerId, String password) {
        try {
            String request = String.format("{\"action\":\"AUTHENTICATE\",\"customerId\":\"%s\",\"password\":\"%s\"}", customerId, password);
            client.send(request);

            String response = (String) client.receive();
            return "OK".equals(response);
        } catch (Exception e) {
            System.err.println("Authentication error: " + e.getMessage());
            return false;
        }
    }
}