package eapli.shodrone.infrastructure.bootstrapers.demo;

import eapli.framework.actions.Action;
import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.authz.domain.model.Username;
import eapli.shodrone.figure.domain.*;
import eapli.shodrone.figurecategory.domain.CategoryCode;
import eapli.shodrone.figurecategory.domain.FigureCategory;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.shodroneusermanagement.domain.ShodroneUser;
import eapli.shodrone.drone.domain.DroneType;

import java.util.Set;

/**
 * The type Figure bootstrapper.
 */
@SuppressWarnings("squid:S106")
public class FigureBootstrapper implements Action {

    @Override
    public boolean execute() {
        System.out.println("Bootstrapping Figures...");
        final TransactionalContext tx = PersistenceContext.repositories().newTransactionalContext();
        tx.beginTransaction();
        try {
            // repos in TX
            final var catRepo = PersistenceContext.repositories().figureCategories(tx);
            final var figRepo = PersistenceContext.repositories().figures(tx);
            final var userRepo = PersistenceContext.repositories().shodroneUsers(tx);

            // fetch categories
            final FigureCategory cat1 = catRepo.findByCode(CategoryCode.valueOf("FCAT-001"))
                    .orElseThrow(() -> new IllegalStateException("Demo category FCAT-001 missing"));
            final FigureCategory cat2 = catRepo.findByCode(CategoryCode.valueOf("FCAT-002"))
                    .orElseThrow(() -> new IllegalStateException("Demo category FCAT-002 missing"));

            // pick a designer that was bootstrapped earlier
            final ShodroneUser designer = userRepo.findByUsername(Username.valueOf("showdesigner"))
                    .orElseThrow(() -> new IllegalStateException("show designer not found"));

            // create & save figures with required drone types
            figRepo.save(new Figure(
                    FigureCode.valueOf("FIG-001"),
                    FigureDescription.valueOf("Lion figure"),
                    DSLCode.valueOf("dsl-lion"),
                    DSLVersion.valueOf("1.0"),
                    FigureType.STATIC,
                    cat1,
                    Set.of(Keyword.valueOf("lion"), Keyword.valueOf("animal")),
                    designer,
                    null, // exclusiveCustomer (null for public figure)
                    Set.of(DroneType.valueOf("QUADCOPTER"), DroneType.valueOf("FIXED_WING"))
            ));
            figRepo.save(new Figure(
                    FigureCode.valueOf("FIG-002"),
                    FigureDescription.valueOf("Square figure"),
                    DSLCode.valueOf("dsl-square"),
                    DSLVersion.valueOf("1.0"),
                    FigureType.STATIC,
                    cat2,
                    Set.of(Keyword.valueOf("square"), Keyword.valueOf("shape")),
                    designer,
                    null,
                    Set.of(DroneType.valueOf("QUADCOPTER"))
            ));
            figRepo.save(new Figure(
                    FigureCode.valueOf("FIG-003"),
                    FigureDescription.valueOf("Circle figure"),
                    DSLCode.valueOf("dsl-circle"),
                    DSLVersion.valueOf("2.0"),
                    FigureType.DYNAMIC,
                    cat2,
                    Set.of(Keyword.valueOf("circle"), Keyword.valueOf("shape")),
                    designer,
                    null,
                    Set.of(DroneType.valueOf("FIXED_WING"))
            ));

            figRepo.save(new Figure(
                    FigureCode.valueOf("FIG-004"),
                    FigureDescription.valueOf("Line and Rectangle choreography"),
                    DSLCode.valueOf("dsl-figure-1"),
                    DSLVersion.valueOf("1.1.23"),
                    FigureType.DYNAMIC,
                    cat1,
                    Set.of(Keyword.valueOf("line"), Keyword.valueOf("rectangle"), Keyword.valueOf("sample")),
                    designer,
                    null,
                    Set.of(DroneType.valueOf("droneTypeA"))
            ));


            figRepo.save(new Figure(
                    FigureCode.valueOf("FIG-005"),
                    FigureDescription.valueOf("Rectangle choreography"),
                    DSLCode.valueOf("dsl-figure-2"),
                    DSLVersion.valueOf("1.1.23"),
                    FigureType.DYNAMIC,
                    cat2,
                    Set.of(Keyword.valueOf("rectangle"), Keyword.valueOf("sample")),
                    designer,
                    null,
                    Set.of(DroneType.valueOf("droneTypeA"))
            ));


            figRepo.save(new Figure(
                    FigureCode.valueOf("FIG-006"),
                    FigureDescription.valueOf("Circle and Circumference choreography"),
                    DSLCode.valueOf("dsl-figure-3"),
                    DSLVersion.valueOf("1.1.23"),
                    FigureType.DYNAMIC,
                    cat2,
                    Set.of(Keyword.valueOf("circle"), Keyword.valueOf("circumference"), Keyword.valueOf("sample")),
                    designer,
                    null,
                    Set.of(DroneType.valueOf("droneTypeA"))
            ));


            figRepo.save(new Figure(
                    FigureCode.valueOf("FIG-007"),
                    FigureDescription.valueOf("Line and Rectangle with rotation"),
                    DSLCode.valueOf("dsl-figure-4"),
                    DSLVersion.valueOf("1.1.23"),
                    FigureType.DYNAMIC,
                    cat1,
                    Set.of(Keyword.valueOf("line"), Keyword.valueOf("rectangle"), Keyword.valueOf("rotation"), Keyword.valueOf("sample")),
                    designer,
                    null,
                    Set.of(DroneType.valueOf("droneTypeA"))
            ));

            tx.commit();
            System.out.println("Bootstrapped Figures.");
            return true;
        } catch (IntegrityViolationException | ConcurrencyException e) {
            tx.rollback();
            System.err.println("Error bootstrapping Figures: " + e.getMessage());
            return false;
        } catch (Exception e) {
            tx.rollback();
            e.printStackTrace();
            return false;
        }
    }
}