package eapli.shodrone.infrastructure.bootstrapers.demo;

import eapli.framework.actions.Action;
import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.shodrone.figurecategory.application.AddFigureCategoryController;
import eapli.shodrone.figurecategory.application.AddFigureCategoryControllerImpl;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * The type Figure category bootstrapper.
 */
public class FigureCategoryBootstrapper implements Action {
    private static final Logger LOGGER = LogManager.getLogger(FigureCategoryBootstrapper.class);
    private final AddFigureCategoryController ctrl = new AddFigureCategoryControllerImpl();

    @Override
    public boolean execute() {
        try {
            // code, name, figureDescription
            ctrl.addFigureCategory("FCAT-001", "Animals", "All animal figures");
            ctrl.addFigureCategory("FCAT-002", "Shapes",  "Geometric shapes");
            ctrl.addFigureCategory("FCAT-003", "Logos",   "Corporate logos");
            LOGGER.info("Bootstrapped FigureCategories");
            return true;
        } catch (final IntegrityViolationException | ConcurrencyException | IllegalArgumentException e) {
            LOGGER.warn("FigureCategory bootstrap skipped (already exists?) – {}", e.getMessage());
            return false;
        }
    }
}