package eapli.backoffice.shodrone.app.backoffice.console.presentation.showrequest.util;


import eapli.shodrone.showrequest.domain.DTO.ShowRequestDTO;

/**
 * The type Show request dto printer.
 */
public class ShowRequestDTOPrinter implements DTOPrinter<ShowRequestDTO> {

    @Override
    public void print(ShowRequestDTO visitee) {
        // Robust handling of potential nulls to prevent NPEs during formatting
        if (visitee == null) {
            System.out.println("<null ShowRequestDTO>");
            return ;
        }

        Long idVal = visitee.id();
        String dateStr = (visitee.showDateTime() != null) ? visitee.showDateTime().toLocalDate().toString() : "N/A";
        // Assuming ShowRequestDTO has location() which returns an object with city()
        String cityStr = (visitee.location() != null && visitee.location().city() != null) ? visitee.location().city() : "N/A";
        String descStr = "N/A";
        if (visitee.showDescription() != null) {
            descStr = visitee.showDescription().length() > 20 ? visitee.showDescription().substring(0, 17) + "..." : visitee.showDescription();
        }
        String statusStr = visitee.status() != null ? visitee.status() : "N/A";

        // Ensure ID is not null before formatting with %d, or format as string
         System.out.printf("ID: %s, Date: %s, City: %s, Desc: %s, Status: %s%n",
                (idVal != null ? idVal.toString() : "N/A"),
                dateStr,
                cityStr,
                descStr,
                statusStr);
    }
}