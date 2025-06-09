package eapli.shodrone.figurecategory.application;

import eapli.framework.application.UseCaseController;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.shodrone.figurecategory.domain.FigureCategory;
import eapli.shodrone.figurecategory.domain.dto.FigureCategoryDTO;
import eapli.shodrone.figurecategory.domain.dto.FigureCategoryDTOMapper;
import eapli.shodrone.figurecategory.repositories.FigureCategoryRepository;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.usermanagement.domain.ShodroneRoles;
import org.apache.logging.log4j.Logger;

import java.util.ArrayList;
import java.util.List;

/**
 * The type List figure categories controller.
 */
@UseCaseController
public class ListFigureCategoryControllerImpl implements ListFigureCategoryController {

    private final AuthorizationService authz = AuthzRegistry.authorizationService();
    private final FigureCategoryRepository figureCategoryRepository = PersistenceContext.repositories().figureCategories();
    private final FigureCategoryDTOMapper dtoMapper = new FigureCategoryDTOMapper();
    private final Logger LOGGER = org.apache.logging.log4j.LogManager.getLogger(ListFigureCategoryControllerImpl.class);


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

}