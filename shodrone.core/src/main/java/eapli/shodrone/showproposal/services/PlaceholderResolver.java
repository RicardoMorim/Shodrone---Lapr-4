package eapli.shodrone.showproposal.services;

import eapli.shodrone.showproposal.domain.ShowProposal;
import eapli.shodrone.showproposaltemplate.domain.ProposalTemplate;

import java.util.Map;

/**
 * Interface for resolving placeholders in proposal templates using show proposal data.
 */
public interface PlaceholderResolver {

    /**
     * Resolves all placeholders in a template based on the provided show proposal data.
     *
     * @param showProposal the show proposal containing the data to resolve placeholders
     * @param template     the template containing placeholders to resolve
     * @return a map of placeholder names to their resolved values
     */
    Map<String, String> resolvePlaceholders(ShowProposal showProposal, ProposalTemplate template);

    /**
     * Resolves a specific placeholder using show proposal data.
     *
     * @param placeholderName the name of the placeholder to resolve
     * @param showProposal    the show proposal containing the data
     * @return the resolved value for the placeholder, or null if not resolvable
     */
    String resolvePlaceholder(String placeholderName, ShowProposal showProposal);

    /**
     * Resolves drone list placeholders.
     *
     * @param showProposal the show proposal containing drone data
     * @return formatted string with drone list
     */
    String resolveDroneList(ShowProposal showProposal);

    /**
     * Resolves figure list placeholders.
     *
     * @param showProposal the show proposal containing figure data
     * @return formatted string with figure list
     */
    String resolveFigureList(ShowProposal showProposal);
}
