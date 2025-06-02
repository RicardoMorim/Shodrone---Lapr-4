package eapli.shodrone.figurecategory.application;

import eapli.framework.application.UseCaseController;
import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.shodrone.figurecategory.domain.CategoryCode;
import eapli.shodrone.figurecategory.domain.CategoryDescription;
import eapli.shodrone.figurecategory.domain.CategoryName;
import eapli.shodrone.figurecategory.domain.FigureCategory;
import eapli.shodrone.figurecategory.domain.dto.FigureCategoryDTO;
import eapli.shodrone.figurecategory.domain.dto.FigureCategoryDTOMapper;
import eapli.shodrone.figurecategory.repositories.FigureCategoryRepository;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.usermanagement.domain.ShodroneRoles;

/**
 * The type Figure category controller.
 */
@UseCaseController
public class AddFigureCategoryControllerImpl implements AddFigureCategoryController {
    private final AuthorizationService authz = AuthzRegistry.authorizationService();
    private final FigureCategoryDTOMapper dtoMapper = new FigureCategoryDTOMapper();


    @Override
    public FigureCategoryDTO addFigureCategory(String categoryCodeStr, String categoryNameStr, String categoryDescriptionStr)
            throws IntegrityViolationException, IllegalArgumentException, ConcurrencyException {

        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.SHOW_DESIGNER, ShodroneRoles.ADMIN);

        final CategoryCode code = CategoryCode.valueOf(categoryCodeStr);
        final CategoryName name = CategoryName.valueOf(categoryNameStr);
        final CategoryDescription description = CategoryDescription.valueOf(categoryDescriptionStr);

        final FigureCategory newFigureCategory = new FigureCategory(code, name, description);
        FigureCategory savedFigureCategory;

        // Using a transactional context for repository operations that modify data
        final TransactionalContext txCtx = PersistenceContext.repositories().newTransactionalContext();
        try {
            txCtx.beginTransaction();
            // Getting the repository instance within the transaction
            final FigureCategoryRepository repoInTx = PersistenceContext.repositories().figureCategories(txCtx);

            // Uniqueness check for name (case-insensitive via repository method)
            if (repoInTx.findByName(name).isPresent()) {
                throw new IntegrityViolationException("A figure category with the name '" + name + "' already exists.");
            }
            // Uniqueness check for code
            if (repoInTx.findByCode(code).isPresent()) {
                throw new IntegrityViolationException("A figure category with the code '" + code + "' already exists.");
            }

            savedFigureCategory = repoInTx.save(newFigureCategory);
            txCtx.commit();
        } catch (final IntegrityViolationException | ConcurrencyException e) {
            if (txCtx.isActive()) txCtx.rollback();
            throw e;
        } catch (final Exception e) {
            // Checks if the cause is a database constraint violation
            Throwable cause = e;
            while (cause != null) {
                if (cause instanceof IntegrityViolationException) {
                    throw (IntegrityViolationException) cause;
                }
                if (cause.getClass().getSimpleName().toLowerCase().contains("constraintviolation")) {
                    throw new IntegrityViolationException("category_name", e);
                }
                cause = cause.getCause();
            }
            if (txCtx.isActive()) txCtx.rollback();
            throw new RuntimeException("An unexpected error occurred while saving the figure category: " + e.getMessage(), e);
        }

        return dtoMapper.toDTO(savedFigureCategory);
    }



   
}