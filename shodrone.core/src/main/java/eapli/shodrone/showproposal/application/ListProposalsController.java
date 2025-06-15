package eapli.shodrone.showproposal.application;

import eapli.shodrone.customer.domain.VATNumber;
import eapli.shodrone.showproposal.domain.ShowProposal;

import java.util.List;

/**
 * Controller interface for listing show proposals
 */
public interface ListProposalsController {

    /**
     * Get SENT proposals for a customer identified by VAT string
     * Customer representatives can only see proposals in SENT status
     *
     * @param vatString The VAT number as string
     * @return List of SENT ShowProposal objects for the customer
     */
    List<ShowProposal> getProposalsForUser(String vatString);

    /**
     * Get proposals for a specific customer by VAT number (filtered to SENT status)
     *
     * @param customerVat The customer VAT number
     * @return List of SENT ShowProposal objects
     */
    List<ShowProposal> getSentProposalsForCustomer(VATNumber customerVat);
}
