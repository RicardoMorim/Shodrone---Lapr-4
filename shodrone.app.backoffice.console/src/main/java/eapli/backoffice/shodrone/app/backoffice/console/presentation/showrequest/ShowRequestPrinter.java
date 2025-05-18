package eapli.backoffice.shodrone.app.backoffice.console.presentation.showrequest;

import eapli.framework.visitor.Visitor;
import eapli.shodrone.showrequest.domain.ShowRequest;

import java.time.format.DateTimeFormatter;

/**
 * The type Show request printer.
 */
public class ShowRequestPrinter implements Visitor<ShowRequest> {

    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    @Override
    public void visit(final ShowRequest visitee) {
        String idDisplay = (visitee.identity() != null) ? visitee.identity().toString() : "N/A";
        // If ShowRequest.identity() might be a complex object, ensure its toString() is concise.
        // Or, if you have a simple Long ID:
        // String idDisplay = (visitee.getId() != null) ? visitee.getId().toString() : "N/A";
        // Based on your previous code:
        if (visitee.getId() != null && (visitee.identity() == null || visitee.identity().toString().isEmpty() || "N/A (New)".equals(idDisplay))) {
            idDisplay = visitee.getId().toString(); // Prefer simpler ID if available and identity() is verbose
        }
        // Ensure idDisplay itself is not excessively long for the column
        if (idDisplay.length() > 13) {
            idDisplay = idDisplay.substring(0, 10) + "...";
        }


        String dateTimeDisplay = (visitee.getTime() != null && visitee.getTime().dateTime() != null)
                ? visitee.getTime().dateTime().format(DATE_TIME_FORMATTER)
                : "N/A";

        String descriptionDisplay = (visitee.getDescription() != null && visitee.getDescription().value() != null)
                ? visitee.getDescription().value()
                : "N/A";
        // Truncate figureDescription to fit the new column width
        if (descriptionDisplay.length() > 25) {
            descriptionDisplay = descriptionDisplay.substring(0, 22) + "...";
        }

        String statusDisplay = visitee.getStatus() != null ? visitee.getStatus().toString() : "N/A";
        if (statusDisplay.length() > 10) {
            statusDisplay = statusDisplay.substring(0, 7) + "...";
        }


        String droneCountDisplay = (visitee.getRequestedDroneCount() != null)
                ? Integer.toString(visitee.getRequestedDroneCount().value())
                : "N/A";
        if (droneCountDisplay.length() > 8) {
            droneCountDisplay = droneCountDisplay.substring(0, 5) + "...";
        }

        // New format string for aligned columns:
        // Request ID (13) | Date & Time (18) | FigureDescription (25) | Status (10) | Drones (8)
        System.out.printf("%-13s | %-18s | %-25s | %-10s | %-8s",
                idDisplay,
                dateTimeDisplay,
                descriptionDisplay,
                statusDisplay,
                droneCountDisplay);
    }
}