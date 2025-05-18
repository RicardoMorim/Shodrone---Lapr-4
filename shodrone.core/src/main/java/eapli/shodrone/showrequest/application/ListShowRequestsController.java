package eapli.shodrone.showrequest.application;

import eapli.framework.application.UseCaseController;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.shodrone.customer.domain.Customer;
import eapli.shodrone.customer.domain.VATNumber;
import eapli.shodrone.customer.repositories.CustomerRepositoryInterface;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.showrequest.domain.ShowRequest;
import eapli.shodrone.showrequest.repositories.ShowRequestRepository;
import eapli.shodrone.usermanagement.domain.ShodroneRoles;

import java.util.Optional;

/**
 * The type List show requests controller.
 */
@UseCaseController
public class ListShowRequestsController {

    private final AuthorizationService authz = AuthzRegistry.authorizationService();
    private final ShowRequestRepository showRequestRepo = PersistenceContext.repositories().showRequests();
    private final CustomerRepositoryInterface customerRepo = PersistenceContext.repositories().customers(); // Assuming this exists

    /**
     * Lists all show requests for a given client, identified by their VAT number.
     *
     * @param customerVatString The VAT number of the customer as a String.
     * @return An iterable of ShowRequest objects.
     * @throws IllegalArgumentException                                                          if the customerVatString is invalid or customer not found.
     * @throws eapli.framework.infrastructure.authz.application.exceptions.UnauthorizedException if the user is not authorized.
     */
    public Iterable<ShowRequest> listShowRequestsByClient(String customerVatString) {

        try{
            authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.CRM_MANAGER, ShodroneRoles.ADMIN);
        }catch (Exception e){
            throw new IllegalArgumentException("User not authorized to list show requests.");
        }

        if (customerVatString == null || customerVatString.trim().isEmpty()) {
            throw new IllegalArgumentException("Customer VAT number cannot be empty.");
        }

        final VATNumber customerVat;
        try {
            customerVat = VATNumber.valueOf(customerVatString);
        } catch (final IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid VAT number format: " + customerVatString, e);
        }

        // Validate if customer exists
        final Optional<Customer> customer = customerRepo.ofIdentity(customerVat);
        if (customer.isEmpty()) {
            throw new IllegalArgumentException("Customer with VAT " + customerVatString + " not found.");
        }

        return showRequestRepo.findByCustomerVat(customerVat);
    }
}