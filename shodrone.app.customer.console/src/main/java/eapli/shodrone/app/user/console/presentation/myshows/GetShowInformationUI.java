package eapli.shodrone.app.user.console.presentation.myshows;

import eapli.framework.presentation.console.AbstractUI;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

/**
 * The type Get show information ui.
 */
public class GetShowInformationUI extends AbstractUI {

    @Override
    protected boolean doShow() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Show ID: ");
        String showId = scanner.nextLine().trim();

        if (showId.isEmpty()) {
            System.out.println("Show ID cannot be empty.");
            return true;
        }

        try (Socket socket = new Socket("localhost", 12345);
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {

            out.println("GET_SHOW_INFO;id=" + showId);
            String response = in.readLine();

            if (response != null && response.startsWith("SHOW_INFO")) {
                // Example: SHOW_INFO;id=...;date=...;time=...;location=...;duration=...;droneModels=...;figures=...
                String[] fields = response.split(";");
                for (String field : fields) {
                    if (field.contains("=")) {
                        String[] kv = field.split("=", 2);
                        System.out.printf("%s: %s%n", kv[0], kv[1]);
                    }
                }
            } else if (response != null) {
                System.out.println("Server response: " + response);
            } else {
                System.out.println("No response from server.");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        return true;
    }

    @Override
    public String headline() {
        return "Get Show Information";
    }
}