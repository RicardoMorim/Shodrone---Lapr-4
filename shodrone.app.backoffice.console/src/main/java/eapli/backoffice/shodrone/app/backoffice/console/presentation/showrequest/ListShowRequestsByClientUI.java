package eapli.backoffice.shodrone.app.backoffice.console.presentation.showrequest;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractListUI;
import eapli.framework.visitor.Visitor;
import eapli.shodrone.showrequest.application.ListShowRequestsController;
import eapli.shodrone.showrequest.domain.ShowRequest;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Collections;

/**
 * The type List show requests by client ui.
 */
@SuppressWarnings("java:S106") // System.out usage is typical in console UIs
public class ListShowRequestsByClientUI extends AbstractListUI<ShowRequest> {
    private static final Logger LOGGER = LogManager.getLogger(ListShowRequestsByClientUI.class);

    private final ListShowRequestsController theController = new ListShowRequestsController();
    private final ShowRequestPrinter printer = new ShowRequestPrinter();

    @Override
    protected Iterable<ShowRequest> elements() {
        Iterable<ShowRequest> requests;
        try {
            final String customerVat = Console.readLine("Enter Customer VAT Number:");
            if (customerVat == null || customerVat.trim().isEmpty()) {
                System.out.println("Error: Customer VAT number cannot be empty.");
                return Collections.emptyList();
            }
            requests = this.theController.listShowRequestsByClient(customerVat);
        } catch (final IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
            LOGGER.warn("Error listing show requests by client: {}", e.getMessage());
            return Collections.emptyList();
        } catch (final Exception e) {
            System.out.println("An unexpected error occurred. Please check the logs.");
            LOGGER.error("Unexpected error in ListShowRequestsByClientUI.", e);
            return Collections.emptyList();
        }
        return requests;
    }

    @Override
    protected Visitor<ShowRequest> elementPrinter() {
        return this.printer;
    }

    @Override
    protected String elementName() {
        return "Show Request";
    }

    @Override
    protected String listHeader() {
        // New header format to match the printer's column widths:
        // Request ID (13) | Date & Time (18) | FigureDescription (25) | Status (10) | Drones (8)
        return String.format("%-13s | %-18s | %-25s | %-10s | %-8s",
                "Request ID", "Date & Time", "FigureDescription", "Status", "Drones");
    }

    @Override
    protected String emptyMessage() {
        return "No show requests found for the specified client.";
    }

    @Override
    public String headline() {
        return "List Show Requests by Client";
    }
}