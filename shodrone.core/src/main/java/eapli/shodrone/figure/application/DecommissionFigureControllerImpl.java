package eapli.shodrone.figure.application;

import eapli.framework.application.UseCaseController;
import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.shodrone.figure.domain.DTO.FigureDTO;
import eapli.shodrone.figure.domain.DTO.FigureDTOMapper;
import eapli.shodrone.figure.domain.Figure;
import eapli.shodrone.figure.domain.FigureCode;
import eapli.shodrone.figure.repositories.FigureRepository;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.usermanagement.domain.ShodroneRoles;

import java.util.NoSuchElementException;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@UseCaseController
public class DecommissionFigureControllerImpl implements DecommissionFigureController {

    private final AuthorizationService authz = AuthzRegistry.authorizationService();
    private final FigureRepository figureRepository = PersistenceContext.repositories().figures();
    private final FigureDTOMapper figureDTOMapper = new FigureDTOMapper();

    public DecommissionFigureControllerImpl() {
        // Default constructor
    }

    @Override
    public Iterable<FigureDTO> listActiveFigures() {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.CRM_MANAGER, ShodroneRoles.ADMIN);

        final Iterable<Figure> activeFigures = this.figureRepository.findAllActive();
        return StreamSupport.stream(activeFigures.spliterator(), false)
                .map(figureDTOMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public FigureDTO decommissionFigure(FigureCode figureCode)
            throws IllegalArgumentException, NoSuchElementException, IllegalStateException, ConcurrencyException {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.CRM_MANAGER, ShodroneRoles.ADMIN);

        if (figureCode == null) {
            throw new IllegalArgumentException("Figure code cannot be null.");
        }

        Figure figureToDecommission = figureRepository.findByCode(figureCode)
                .orElseThrow(() -> new NoSuchElementException("Figure with code " + figureCode + " not found."));

        figureToDecommission.decommission(); // This might throw IllegalStateException

        Figure updatedFigure = figureRepository.save(figureToDecommission); // This might throw ConcurrencyException

        return figureDTOMapper.toDTO(updatedFigure);
    }
}