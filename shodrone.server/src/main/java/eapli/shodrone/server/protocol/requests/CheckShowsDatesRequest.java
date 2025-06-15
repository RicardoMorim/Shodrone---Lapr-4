package eapli.shodrone.server.protocol.requests;

import eapli.shodrone.show.application.CheckShowDatesController;
import eapli.shodrone.show.domain.dto.ShowDTO;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * The type Check shows dates request.
 */
public class CheckShowsDatesRequest extends ShodroneProtocolRequest {
    /**
     * The Params.
     */
    public final Map<String, String> params;

    /**
     * Instantiates a new Check shows dates request.
     *
     * @param params the params
     */
    public CheckShowsDatesRequest(Map<String, String> params) {
        super("CHECK_SHOWS_DATES");
        this.params = params;
    }

    @Override
    public String execute() {
        String username = params.get("username");
        if (username == null || username.isBlank()) {
            System.out.println("[SERVER] [CheckShowsDatesRequest] Missing username parameter");
            return buildBadRequest("Missing username parameter");
        }
        try {
            System.out.println("[SERVER] [CheckShowsDatesRequest] Fetching shows for username: " + username);
            CheckShowDatesController controller = new CheckShowDatesController();
            List<ShowDTO> shows = controller.checkShowDates(username);
            System.out.println("[SERVER] [CheckShowsDatesRequest] Fetched " + shows.size() + " show(s) for username: " + username);

            if (shows.isEmpty()) {
                return "SHOWS_DATES;NONE";
            }

            for (ShowDTO show : shows) {
                System.out.printf("[SERVER] [CheckShowsDatesRequest] Show: date=%s, time=%s, location=%s, duration=%s%n",
                        show.getDate(), show.getTime(), show.getLocation(), show.getDuration());
            }

            String result = shows.stream()
                    .map(show -> String.format(
                            "date=%s;time=%s;location=%s;duration=%s",
                            show.getDate(),
                            show.getTime(),
                            show.getLocation(),
                            show.getDuration()
                    ))
                    .collect(Collectors.joining("|"));
            return "SHOWS_DATES;" + result;

        } catch (Exception e) {
            System.err.println("[SERVER] [CheckShowsDatesRequest] Error fetching show dates for username " + username + ": " + e.getMessage());
            e.printStackTrace();
            return buildServerError("Error fetching show dates: " + e.getMessage());
        }
    }
}