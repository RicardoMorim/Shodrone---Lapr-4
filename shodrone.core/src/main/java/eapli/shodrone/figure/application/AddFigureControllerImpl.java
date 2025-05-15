package eapli.shodrone.figure.application;

import eapli.framework.application.UseCaseController;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.shodrone.customer.domain.Customer;
import eapli.shodrone.customer.domain.VATNumber;
import eapli.shodrone.customer.repositories.CustomerRepositoryInterface;
import eapli.shodrone.figure.domain.*;
import eapli.shodrone.figure.domain.DTO.FigureDTO;
import eapli.shodrone.figure.domain.DTO.FigureDTOMapper;
import eapli.shodrone.figure.repositories.FigureRepository;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.shodroneusermanagement.domain.ShodroneUser;
import eapli.shodrone.shodroneusermanagement.repositories.ShodroneUserRepository;
import eapli.shodrone.usermanagement.domain.ShodroneRoles;

import java.util.HashSet;
import java.util.NoSuchElementException; // For customer not found
import java.util.Set;
import java.util.stream.Collectors;

@UseCaseController
public class AddFigureControllerImpl implements AddFigureController {

    private final AuthorizationService authz = AuthzRegistry.authorizationService();
    private final FigureRepository figureRepository = PersistenceContext.repositories().figures();
    private final CustomerRepositoryInterface customerRepository = PersistenceContext.repositories().customers();
    private final ShodroneUserRepository shodroneUserRepository = PersistenceContext.repositories().shodroneUsers();
    private final FigureDTOMapper figureDTOMapper = new FigureDTOMapper();
    private final FigureBuilder figureBuilder = new FigureBuilder();


    @Override
    public FigureDTO addFigure(String codeStr, String descriptionStr, String categoryStr, Set<String> keywordStrs,
                               String dslCodeStr, String dslVersionStr, FigureType figureType,
                               boolean isPublic, String exclusiveToCustomerVatStr)
            throws IntegrityViolationException, IllegalArgumentException {

        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.SHOW_DESIGNER, ShodroneRoles.ADMIN); // Allow ADMIN too for setup/testing

        SystemUser currentUser = authz.loggedinUserWithPermissions()
                .orElseThrow(() -> new IllegalStateException("No authenticated user found."));

        ShodroneUser designer = shodroneUserRepository.findByUsername(currentUser.username())
                .orElseThrow(() -> new IllegalStateException("Designer profile not found for current user: " + currentUser.username()));

        FigureCode figureCode = FigureCode.valueOf(codeStr);
        if (figureRepository.findByCode(figureCode).isPresent()) {
            throw new IntegrityViolationException("Figure with code " + figureCode + " already exists.");
        }

        Customer exclusiveCustomer = null;
        if (!isPublic) {
            if (exclusiveToCustomerVatStr == null || exclusiveToCustomerVatStr.isBlank()) {
                throw new IllegalArgumentException("Customer VAT must be provided for exclusive figures.");
            }
            VATNumber customerVat = VATNumber.valueOf(exclusiveToCustomerVatStr);
            exclusiveCustomer = customerRepository.findByVATNumber(customerVat)
                    .orElseThrow(() -> new NoSuchElementException("Customer with VAT " + customerVat + " not found."));
        }

        Set<Keyword> keywords = new HashSet<>();
        if (keywordStrs != null) {
            keywords = keywordStrs.stream().map(Keyword::valueOf).collect(Collectors.toSet());
        }

        figureBuilder.withCode(figureCode)
                .withDescription(descriptionStr)
                .withCategory(categoryStr)
                .withKeywords(keywords) // Pass the Set<Keyword>
                .withDslCode(dslCodeStr)
                .withDslVersion(dslVersionStr)
                .withType(figureType)
                .designedBy(designer);

        if (isPublic) {
            figureBuilder.forPublicUse();
        } else {
            figureBuilder.exclusiveTo(exclusiveCustomer);
        }

        Figure newFigure = figureBuilder.build();
        Figure savedFigure = figureRepository.save(newFigure);

        return figureDTOMapper.toDTO(savedFigure);
    }
}