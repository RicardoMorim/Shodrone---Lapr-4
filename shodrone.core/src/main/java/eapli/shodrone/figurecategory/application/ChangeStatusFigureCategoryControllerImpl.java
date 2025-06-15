package eapli.shodrone.figurecategory.application;

import eapli.framework.application.UseCaseController;
import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.shodrone.figurecategory.domain.CategoryCode;
import eapli.shodrone.figurecategory.domain.FigureCategory;
import eapli.shodrone.figurecategory.domain.dto.FigureCategoryDTO;
import eapli.shodrone.figurecategory.domain.dto.FigureCategoryDTOMapper;
import eapli.shodrone.figurecategory.repositories.FigureCategoryRepository;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.usermanagement.domain.ShodroneRoles;
import org.apache.logging.log4j.Logger;
import org.eclipse.persistence.exceptions.TransactionException;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

/**
 * The type Change status figure category controller.
 */
@UseCaseController
public class ChangeStatusFigureCategoryControllerImpl implements ChangeStatusFigureCategoryController {

    private final AuthorizationService authz = AuthzRegistry.authorizationService();
    private final FigureCategoryRepository figureCategoryRepository = PersistenceContext.repositories().figureCategories();
    private final FigureCategoryDTOMapper dtoMapper = new FigureCategoryDTOMapper();
    private final Logger LOGGER = org.apache.logging.log4j.LogManager.getLogger(ChangeStatusFigureCategoryControllerImpl.class);

    @Override
    public Iterable<FigureCategoryDTO> listAllFigureCategories() {
        LOGGER.info("Listing all figure categories.");
        // Authorization: Show Designers and CRM Collaborators can list all.
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.SHOW_DESIGNER, ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.ADMIN);

        // Assuming figureCategoryRepository.findAll() retrieves all categories regardless of status.
        // If figureCategoryRepository is JpaAutoTxRepository, findAll() should work without an active transaction for reads.
        Iterable<FigureCategory> allCategories = this.figureCategoryRepository.findAll();

        List<FigureCategoryDTO> dtoList = dtoMapper.toDTOList(allCategories);
        LOGGER.info("Found {} figure categories in total.", dtoList.size());
        return dtoList;
    }

    /**
     * Activates an existing figure category.
     * The category must currently be INACTIVE.
     *
     * @param categoryCodeStr The unique code of the figure category to activate (as a String).
     * @return The FigureCategoryDTO of the updated category.
     * @throws IllegalArgumentException if the categoryCodeStr is null, empty, or malformed for CategoryCode VO.
     * @throws NoSuchElementException   if no figure category with the given code exists.
     * @throws IllegalStateException    if the figure category is already ACTIVE.
     * @throws ConcurrencyException     if there's a data concurrency issue during the update.
     */
    @Override
    public FigureCategoryDTO activateFigureCategory(String categoryCodeStr)
            throws IllegalArgumentException, NoSuchElementException, IllegalStateException, ConcurrencyException {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.SHOW_DESIGNER, ShodroneRoles.ADMIN);
        LOGGER.info("Attempting to activate figure category with code: {}", categoryCodeStr);

        final CategoryCode code;
        try {
            code = CategoryCode.valueOf(categoryCodeStr);
        } catch (final IllegalArgumentException e) {
            LOGGER.warn("Invalid category code format for activation: {}", categoryCodeStr, e);
            throw e;
        }

        final TransactionalContext txCtx = PersistenceContext.repositories().newTransactionalContext();
        FigureCategory updatedCategory;
        try {
            txCtx.beginTransaction();
            final FigureCategoryRepository repoInTx = PersistenceContext.repositories().figureCategories(txCtx);

            final Optional<FigureCategory> optCategory = repoInTx.findByCode(code);
            if (optCategory.isEmpty()) {
                LOGGER.warn("Figure category with code {} not found for activation.", code);
                throw new NoSuchElementException("Figure category with code " + code + " not found.");
            }

            final FigureCategory category = optCategory.get();
            category.activate(); // Domain logic for activation + IllegalStateException if already active
            updatedCategory = repoInTx.save(category);

            txCtx.commit();
            LOGGER.info("Successfully activated figure category with code: {}", code);
        } catch (final IllegalStateException | NoSuchElementException | ConcurrencyException e) {
            LOGGER.warn("Failed to activate figure category {}: {}", code, e.getMessage());
            if (txCtx.isActive()) txCtx.rollback();
            throw e; // Re-throw specific exceptions
        } catch (final Exception e) { // Catch other runtime exceptions during transaction
            LOGGER.error("Unexpected error activating figure category {}: {}", code, e.getMessage(), e);
            if (txCtx.isActive()) txCtx.rollback();
            throw new TransactionException("An unexpected error occurred while activating the figure category: " + code, e);
        }
        return dtoMapper.toDTO(updatedCategory);
    }
    /**
     * Deactivates an existing figure category.
     * The category must currently be ACTIVE.
     * Inactivated categories cannot be used when creating new figures.
     *
     * @param categoryCodeStr The unique code of the figure category to deactivate (as a String).
     * @return The FigureCategoryDTO of the updated category.
     * @throws IllegalArgumentException if the categoryCodeStr is null, empty, or malformed for CategoryCode VO.
     * @throws NoSuchElementException   if no figure category with the given code exists.
     * @throws IllegalStateException    if the figure category is already INACTIVE.
     * @throws ConcurrencyException     if there's a data concurrency issue during the update.
     */
    @Override
    public FigureCategoryDTO deactivateFigureCategory(String categoryCodeStr)
            throws IllegalArgumentException, NoSuchElementException, IllegalStateException, ConcurrencyException {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.SHOW_DESIGNER, ShodroneRoles.ADMIN);
        LOGGER.info("Attempting to deactivate figure category with code: {}", categoryCodeStr);

        final CategoryCode code;
        try {
            code = CategoryCode.valueOf(categoryCodeStr);
        } catch (final IllegalArgumentException e) {
            LOGGER.warn("Invalid category code format for deactivation: {}", categoryCodeStr, e);
            throw e;
        }

        final TransactionalContext txCtx = PersistenceContext.repositories().newTransactionalContext();
        FigureCategory updatedCategory;
        try {
            txCtx.beginTransaction();
            final FigureCategoryRepository repoInTx = PersistenceContext.repositories().figureCategories(txCtx);

            final Optional<FigureCategory> optCategory = repoInTx.findByCode(code);
            if (optCategory.isEmpty()) {
                LOGGER.warn("Figure category with code {} not found for deactivation.", code);
                throw new NoSuchElementException("Figure category with code " + code + " not found.");
            }

            final FigureCategory category = optCategory.get();
            category.deactivate(); // Domain logic for deactivation + IllegalStateException if already inactive
            updatedCategory = repoInTx.save(category);

            txCtx.commit();
            LOGGER.info("Successfully deactivated figure category with code: {}", code);
        } catch (final IllegalStateException | NoSuchElementException | ConcurrencyException e) {
            LOGGER.warn("Failed to deactivate figure category {}: {}", code, e.getMessage());
            if (txCtx.isActive()) txCtx.rollback();
            throw e; // Re-throw specific exceptions
        } catch (final Exception e) { // Catch other runtime exceptions during transaction
            LOGGER.error("Unexpected error deactivating figure category {}: {}", code, e.getMessage(), e);
            if (txCtx.isActive()) txCtx.rollback();
            throw new TransactionException("An unexpected error occurred while deactivating the figure category: " + code, e);
        }
        return dtoMapper.toDTO(updatedCategory);
    }
}