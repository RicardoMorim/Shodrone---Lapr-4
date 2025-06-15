package eapli.shodrone.showproposal.services;

import eapli.shodrone.showproposal.domain.ShowProposal;
import eapli.shodrone.showproposal.domain.ShowProposalDrone;
import eapli.shodrone.showproposal.domain.ShowProposalFigure;
import eapli.shodrone.showproposaltemplate.domain.ProposalTemplate;
import eapli.shodrone.showrequest.domain.Place;
import eapli.shodrone.showrequest.domain.Time;

import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Implementation of PlaceholderResolver that extracts data from ShowProposal
 * and resolves template placeholders.
 */
public class PlaceholderResolverImpl implements PlaceholderResolver {

    private static final Pattern PLACEHOLDER_PATTERN = Pattern.compile("\\[([^\\]]+)\\]");
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    @Override
    public Map<String, String> resolvePlaceholders(ShowProposal showProposal, ProposalTemplate template) {
        Map<String, String> placeholders = new HashMap<>();

        // Find all placeholders in the template content
        String content = template.content().content();
        Matcher matcher = PLACEHOLDER_PATTERN.matcher(content);

        while (matcher.find()) {
            String placeholderName = matcher.group(1);
            String resolvedValue = resolvePlaceholder(placeholderName, showProposal);
            if (resolvedValue != null) {
                placeholders.put(placeholderName, resolvedValue);
            }
        }

        return placeholders;
    }

    @Override
    public String resolvePlaceholder(String placeholderName, ShowProposal showProposal) {
        switch (placeholderName.toLowerCase()) {
            // Customer information
            case "company name":
                return showProposal.getShowRequest().getCustomer().getName().toString();

            case "vat number":
                return showProposal.getCustomerVat().toString();

            // Proposal information
            case "proposal number":
            case "show proposal number":
                return showProposal.identity().toString();

            case "date":
                return showProposal.getCreationDate().toString();

            // Show details
            case "date of the event":
                return showProposal.getShowTime().dateTime().format(DATE_FORMATTER);

            case "time of the event":
            case "hora":
                return showProposal.getShowTime().dateTime().format(DATE_TIME_FORMATTER);

            case "duration":
                return String.valueOf(showProposal.getDuration().minutes());

            // Location information
            case "address with postal code and country":
                return formatAddress(showProposal.getShowPlace());

            case "gps coordinates of the location":
                return formatAddressAsLocation(showProposal.getShowPlace());

            // CRM Manager
            case "crm manager name":
                return showProposal.getCreatedBy().toString();

            // Link to simulation video
            case "link to show's simulation video":
                return showProposal.getVideoFile().isPresent() ?
                    showProposal.getVideoFile().toString() : "Video not available";

            // Insurance value
            case "valor do seguro":
                return String.valueOf(calculateEnsurance(showProposal));

            default:
                return null;
        }
    }

    /**
     * Calculate ensurance double.
     *
     * @param showProposal the show proposal
     * @return the double
     */
    public static double calculateEnsurance(ShowProposal showProposal) {
        // get number of drones
        int numberOfDrones = 0;
        for (ShowProposalDrone drone : showProposal.getProposalDrones()) {
            numberOfDrones += drone.getQuantity();
        }

        // get number of figures
        int numberOfFigures = 0;
        for (ShowProposalFigure figure : showProposal.getFigures()) {
            numberOfFigures += figure.getPosition();
        }

        // get show duration
        int showDuration = showProposal.getDuration().minutes();

        // calculate insurance value
        float insuranceValue = 0;
        if (numberOfDrones > 0) {
            insuranceValue += numberOfDrones * 10;
        }
        if (numberOfFigures > 0) {
            insuranceValue += numberOfFigures * 2;
        }
        if (showDuration > 0) {
            insuranceValue += showDuration * 3;
        }
        // return insurance value rounded to 2 decimal places
        return (float) Math.round(insuranceValue * 100.0) / 100.0;
    }
    /**
     * Formats address for display in proposals.
     */
    private String formatAddress(Place place) {
        return String.format("%s, %s %s, %s",
            place.street(),
            place.zipCode(),
            place.city(),
            place.country());
    }

    /**
     * Formats address as location description.
     */
    private String formatAddressAsLocation(Place place) {
        return String.format("%s, %s, %s",
            place.street(),
            place.city(),
            place.country());
    }

    /**
     * Resolves drone list placeholders.
     */
    public String resolveDroneList(ShowProposal showProposal) {
        StringBuilder droneList = new StringBuilder();

        for (ShowProposalDrone drone : showProposal.getProposalDrones()) {
            droneList.append(String.format("%s – %d unidades.\n",
                drone.getDroneModel().identity(),
                drone.getQuantity()));
        }

        return droneList.toString();
    }

    /**
     * Resolves figure list placeholders.
     */
    public String resolveFigureList(ShowProposal showProposal) {
        StringBuilder figureList = new StringBuilder();

        for (ShowProposalFigure figure : showProposal.getFigures()) {
            figureList.append(String.format("%d – %s\n",
                figure.getPosition(),
                figure.getFigure().identity()));
        }

        return figureList.toString();
    }
}
