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

import java.util.ArrayList;
import java.util.List;

/**
 * The type Edit figure category controller.
 */
@UseCaseController
public class EditFigureCategoryControllerImpl implements EditFigureCategoryController {

    private final AuthorizationService authz = AuthzRegistry.authorizationService();
    private final FigureCategoryRepository figureCategoryRepository = PersistenceContext.repositories().figureCategories();
    private final FigureCategoryDTOMapper dtoMapper = new FigureCategoryDTOMapper();

    @Override
    public Iterable<FigureCategoryDTO> listAllFigureCategories() {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.SHOW_DESIGNER, ShodroneRoles.ADMIN);
        final Iterable<FigureCategory> all = figureCategoryRepository.findAll();
        final List<FigureCategoryDTO> dtos = new ArrayList<>();
        all.forEach(cat -> dtos.add(dtoMapper.toDTO(cat)));
        return dtos;
    }

    @Override
    public FigureCategoryDTO editFigureCategory(final String categoryCodeStr,
                                                final String newNameStr,
                                                final String newDescriptionStr)
            throws IllegalArgumentException, IntegrityViolationException, ConcurrencyException {

        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.SHOW_DESIGNER, ShodroneRoles.ADMIN);

        if (categoryCodeStr == null || newNameStr == null || newDescriptionStr == null) {
            throw new IllegalArgumentException("Code, name and figureDescription must be provided.");
        }

        final CategoryCode code = CategoryCode.valueOf(categoryCodeStr);
        final CategoryName newName = CategoryName.valueOf(newNameStr);
        final CategoryDescription newDesc = CategoryDescription.valueOf(newDescriptionStr);

        final TransactionalContext tx = PersistenceContext.repositories().newTransactionalContext();
        try {
            tx.beginTransaction();
            final FigureCategoryRepository repoTx = PersistenceContext.repositories().figureCategories(tx);

            final FigureCategory category = repoTx.findByCode(code)
                    .orElseThrow(() -> new IllegalArgumentException("Category not found: " + categoryCodeStr));

            // ensure name uniqueness (except for this same aggregate)
            repoTx.findByName(newName)
                    .filter(other -> !other.identity().equals(code))
                    .ifPresent(other -> {
                        throw new IntegrityViolationException("A category with name '" + newName + "' already exists.");
                    });

            // apply modifications
            category.rename(newName);
            category.updateDescription(newDesc);

            final FigureCategory saved = repoTx.save(category);
            tx.commit();
            return dtoMapper.toDTO(saved);

        } catch (final IllegalArgumentException | IntegrityViolationException | ConcurrencyException e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } catch (final Exception e) {
            if (tx.isActive()) tx.rollback();
            throw new RuntimeException("Unexpected error editing FigureCategory: " + e.getMessage(), e);
        }
    }
}