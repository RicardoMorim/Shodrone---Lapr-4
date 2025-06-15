package eapli.shodrone.app.user.console.presentation.myshows;

import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

/**
 * The type Check shows dates ui.
 */
public class CheckShowsDatesUI extends AbstractUI {

    @Override
    protected boolean doShow() {
        String username = AuthzRegistry.authorizationService()
                .session()
                .orElseThrow(() -> new IllegalStateException("No user session found"))
                .authenticatedUser()
                .identity()
                .toString();

        try (Socket socket = new Socket("localhost", 12345);
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {

            out.println("CHECK_SHOWS_DATES;username=" + username);
            String response = in.readLine();


            if (response != null && response.startsWith("SHOWS_DATES")) {
                String data = response.replaceFirst("SHOWS_DATES\\s*-*>\\s*", "");
                if ("NONE".equals(data.trim())) {
                    System.out.println("No shows scheduled.");
                } else {
                    String[] shows = data.split("\\|");
                    for (String showInfo : shows) {
                        String[] fields = showInfo.split(";");
                        String date = "", time = "", location = "", duration = "";
                        for (String field : fields) {
                            if (field.startsWith("date=")) date = field.split("=", 2)[1];
                            if (field.startsWith("time=")) time = field.split("=", 2)[1];
                            if (field.startsWith("location=")) location = field.split("=", 2)[1];
                            if (field.startsWith("duration=")) duration = field.split("=", 2)[1];
                        }
                        System.out.printf("Date: %s | Time: %s | Location: %s | Duration: %s%n", date, time, location, duration);
                    }
                }
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        return true;
    }

    @Override
    public String headline() {
        return "Check My Show Dates";
    }

}