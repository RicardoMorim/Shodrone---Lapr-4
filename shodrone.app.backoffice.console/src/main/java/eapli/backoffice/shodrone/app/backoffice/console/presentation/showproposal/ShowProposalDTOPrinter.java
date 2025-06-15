package eapli.backoffice.shodrone.app.backoffice.console.presentation.showproposal;

import eapli.backoffice.shodrone.app.backoffice.console.presentation.showrequest.util.DTOPrinter;
import eapli.shodrone.showproposal.domain.dto.ShowProposalDTO;

/**
 * The type Show proposal dto printer.
 */
public class ShowProposalDTOPrinter implements DTOPrinter<ShowProposalDTO> {

    @Override

    public void print(ShowProposalDTO visitee) {
        // Robust handling of potential nulls to prevent NPEs during formatting
        if (visitee == null) {
            System.out.println("<null ShowProposalDTO>");
            return ;
        }

        Long idVal = visitee.id;
        String dateStr = (visitee.showTime != null) ? visitee.showTime.dateTime().toString() : "N/A";
        // Assuming ShowRequestDTO has location() which returns an object with city()
        String cityStr = (visitee.showPlace != null && visitee.showPlace.city() != null) ? visitee.showPlace.city() : "N/A";
        String statusStr = visitee.status != null ? visitee.status : "N/A";

        // Ensure ID is not null before formatting with %d, or format as string
        System.out.printf("ID: %s, Date: %s, City: %s, Status: %s%n",
                (idVal != null ? idVal.toString() : "N/A"),
                dateStr,
                cityStr,
                statusStr);
    }
}
