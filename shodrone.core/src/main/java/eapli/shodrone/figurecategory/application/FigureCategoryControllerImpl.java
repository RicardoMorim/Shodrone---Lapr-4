package eapli.shodrone.figurecategory.application;

import eapli.framework.application.UseCaseController;
import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.shodrone.figurecategory.domain.*;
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

        // Use a transactional context for repository operations that modify data
        final TransactionalContext txCtx = PersistenceContext.repositories().newTransactionalContext();
        try {
            txCtx.beginTransaction();
            // Get the repository instance within the transaction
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
        } catch (final Exception e) { // Catch other runtime exceptions during transaction
            if (txCtx.isActive()) txCtx.rollback();
            // It's often better to wrap in a more specific application exception or rethrow as RuntimeException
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




}