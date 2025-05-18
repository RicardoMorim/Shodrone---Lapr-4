package eapli.shodrone.figure.application;

import eapli.framework.application.UseCaseController;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.shodrone.customer.domain.VATNumber;
import eapli.shodrone.figure.domain.DTO.FigureDTO;
import eapli.shodrone.figure.domain.DTO.FigureDTOMapper;
import eapli.shodrone.figure.domain.Figure;
import eapli.shodrone.figure.repositories.FigureLibrary;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.usermanagement.domain.ShodroneRoles;

import java.util.LinkedHashSet;
import java.util.Optional;
import java.util.Set;

/**
 * The type List active public figures controller.
 */
@UseCaseController
public class ListActivePublicFiguresControllerImpl implements ListActivePublicFiguresController {

    private final AuthorizationService authz = AuthzRegistry.authorizationService();
    private final FigureLibrary figureLibrary = PersistenceContext.repositories().figures();
    private final FigureDTOMapper figureDTOMapper = new FigureDTOMapper();

    /**
     * Retrieves a list of all active public figures.
     *
     * @return An iterable collection of {@link FigureDTO} representing active public figures.
     */
    public Iterable<FigureDTO> listActivePublicFigures() {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.SHOW_DESIGNER, ShodroneRoles.ADMIN, ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.CRM_MANAGER );

        final Iterable<Figure> activePublicFigures = this.figureLibrary.findActivePublicFigures();
        return this.figureDTOMapper.toDTOList(activePublicFigures);
    }

    /**
     * Retrieves a list of active figures relevant for a show proposal context.
     * This includes all active public figures and, if a customer VAT is provided,
     * active figures exclusive to that customer.
     *
     * @param customerVatStrOpt Optional string containing the customer's VAT number.
     * @return An iterable collection of {@link FigureDTO}.
     * @throws IllegalArgumentException if the provided VAT string is invalid.
     */
    public Iterable<FigureDTO> listFiguresForProposal(Optional<String> customerVatStrOpt) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.CRM_MANAGER, ShodroneRoles.SHOW_DESIGNER, ShodroneRoles.ADMIN);

        Set<FigureDTO> combinedFigures = new LinkedHashSet<>();

        // 1. Add all active public figures
        Iterable<Figure> publicFigures = this.figureLibrary.findActivePublicFigures();
        for (Figure fig : publicFigures) {
            combinedFigures.add(this.figureDTOMapper.toDTO(fig));
        }

        // 2. If customer VAT is provided, add their exclusive active figures
        if (customerVatStrOpt.isPresent() && !customerVatStrOpt.get().isBlank()) {
            VATNumber customerVat;
            try {
                customerVat = VATNumber.valueOf(customerVatStrOpt.get());
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException("Invalid Customer VAT number format provided: " + customerVatStrOpt.get(), e);
            }
            Iterable<Figure> customerExclusiveFigures = this.figureLibrary.findActiveFiguresByCustomerVat(customerVat);
            for (Figure fig : customerExclusiveFigures) {
                combinedFigures.add(this.figureDTOMapper.toDTO(fig));
            }
        }
        return combinedFigures;
    }
}