package eapli.backoffice.shodrone.app.backoffice.console.presentation.showproposal;

import eapli.framework.visitor.Visitor;
import eapli.shodrone.showproposal.domain.dto.ShowProposalDTO;

/**
 * Printer for ShowProposalDTO objects.
 * Used to display proposals in console SelectWidget components.
 */
public class ShowProposalPrinter implements Visitor<ShowProposalDTO> {

    @Override
    public void visit(ShowProposalDTO dto) {
        String videoStatus = dto.hasVideo ? "[VIDEO]" : "[NO VIDEO]";
        System.out.printf("ID: %-4d | Customer: %-20s | Status: %-10s | Drones: %-3d | %s%n",
                dto.id,
                truncate(dto.customerName, 20),
                dto.status,
                dto.totalDroneCount,
                videoStatus);
    }

    /**
     * Truncates a string to the specified length, adding "..." if truncated.
     *
     * @param str the string to truncate
     * @param maxLength maximum length
     * @return truncated string
     */
    private String truncate(String str, int maxLength) {
        if (str == null) {
            return "N/A";
        }
        if (str.length() <= maxLength) {
            return str;
        }
        return str.substring(0, maxLength - 3) + "...";
    }
}
