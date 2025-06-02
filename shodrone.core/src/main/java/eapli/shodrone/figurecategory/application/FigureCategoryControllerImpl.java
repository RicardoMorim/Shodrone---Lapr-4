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
import org.apache.logging.log4j.Logger;
import org.eclipse.persistence.exceptions.TransactionException;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

/**
 * The type Figure category controller.
 */
@UseCaseController
public class FigureCategoryControllerImpl implements FigureCategoryController {
    private final Logger LOGGER = org.apache.logging.log4j.LogManager.getLogger(FigureCategoryControllerImpl.class);
    private final AuthorizationService authz = AuthzRegistry.authorizationService();
    private final FigureCategoryDTOMapper dtoMapper = new FigureCategoryDTOMapper();
    private final FigureCategoryRepository figureCategoryRepository = PersistenceContext.repositories().figureCategories();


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
            // Verifica se a causa é uma violação de restrição da base de dados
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



    /**
     * Lists all active figure categories.
     *
     * @return An iterable of FigureCategoryDTOs.
     */
    @Override
    public Iterable<FigureCategoryDTO> listAvailableFigureCategories() {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.CRM_MANAGER, ShodroneRoles.ADMIN, ShodroneRoles.SHOW_DESIGNER);
        // Fetch active categories from the FigureCategoryRepository
        // No need for a new transaction for read-only operations if repo is JpaAutoTxRepository or similar
        Iterable<FigureCategory> activeCategories = this.figureCategoryRepository.findAllActive();
        List<FigureCategoryDTO> dtoList = new ArrayList<>();
        activeCategories.forEach(category -> dtoList.add(dtoMapper.toDTO(category)));
        return dtoList;
    }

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