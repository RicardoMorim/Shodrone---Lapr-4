package eapli.shodrone.figure.application;

import eapli.framework.application.UseCaseController;
import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.validations.Preconditions;
import eapli.shodrone.figure.domain.DTO.FigureDTO;
import eapli.shodrone.figure.domain.DTO.FigureDTOMapper;
import eapli.shodrone.figure.domain.Figure;
import eapli.shodrone.figure.domain.FigureCode;
import eapli.shodrone.figure.repositories.FigureLibrary;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.usermanagement.domain.ShodroneRoles;

import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

/**
 * The type Decommission figure controller.
 */
@UseCaseController
public class DecommissionFigureControllerImpl implements DecommissionFigureController {

    private final AuthorizationService authz = AuthzRegistry.authorizationService();
    private final FigureLibrary figureLibrary = PersistenceContext.repositories().figures();
    private final FigureDTOMapper figureDTOMapper = new FigureDTOMapper();

    /**
     * Instantiates a new Decommission figure controller.
     */
    public DecommissionFigureControllerImpl() {
        // Default constructor
    }

    @Override
    public Iterable<FigureDTO> listActiveFigures() {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.CRM_MANAGER, ShodroneRoles.ADMIN);

        final Iterable<Figure> activeFigures = this.figureLibrary.findAllActive();
        return StreamSupport.stream(activeFigures.spliterator(), false)
                .map(figureDTOMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public FigureDTO decommissionFigure(FigureCode figureCode)
            throws IllegalArgumentException, NoSuchElementException, IllegalStateException, ConcurrencyException {

        // Authorization check
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.SHOW_DESIGNER, ShodroneRoles.ADMIN);

        // Input validation
        Preconditions.nonNull(figureCode, "Figure code cannot be null");

        // Create a transactional context
        final TransactionalContext txCtx = PersistenceContext.repositories().newTransactionalContext();
        final FigureLibrary figureRepo = PersistenceContext.repositories().figures(txCtx);

        txCtx.beginTransaction(); // Begin the transaction

        try {
            // Find the figure
            Optional<Figure> optFigure = figureRepo.ofIdentity(figureCode);
            if (optFigure.isEmpty()) {
                throw new NoSuchElementException("No figure found with code " + figureCode);
            }

            Figure figure = optFigure.get();

            // Decommission the figure
            figure.decommission();

            // Save changes
            figureRepo.save(figure);

            // Commit the transaction
            txCtx.commit();

            // Return the updated figure as DTO
            return figureDTOMapper.toDTO(figure);

        } catch (final IllegalStateException e) {
            txCtx.rollback();
            throw e;
        } catch (final ConcurrencyException e) {
            txCtx.rollback();
            throw e;
        } catch (final Exception e) {
            txCtx.rollback();
            throw new IllegalStateException("Error decommissioning figure: " + e.getMessage(), e);
        }
    }
}