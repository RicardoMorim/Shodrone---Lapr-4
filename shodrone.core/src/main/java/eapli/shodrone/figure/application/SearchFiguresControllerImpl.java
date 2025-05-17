package eapli.shodrone.figure.application;

import eapli.framework.application.UseCaseController;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.shodrone.figure.domain.DTO.FigureDTO;
import eapli.shodrone.figure.domain.DTO.FigureDTOMapper;
import eapli.shodrone.figure.domain.Figure;
import eapli.shodrone.figure.repositories.FigureRepository;
import eapli.shodrone.figurecategory.domain.FigureCategory;
import eapli.shodrone.figurecategory.domain.dto.FigureCategoryDTO;
import eapli.shodrone.figurecategory.domain.dto.FigureCategoryDTOMapper;
import eapli.shodrone.figurecategory.repositories.FigureCategoryRepository;
import eapli.shodrone.infraestructure.util.search.SearchNormalizer;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.usermanagement.domain.ShodroneRoles;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@UseCaseController
public class SearchFiguresControllerImpl implements SearchFiguresController {

    private final AuthorizationService authz = AuthzRegistry.authorizationService();
    private final FigureRepository figureRepository = PersistenceContext.repositories().figures();
    private final FigureCategoryRepository categoriaRepository = PersistenceContext.repositories().figureCategories();
    private final FigureDTOMapper figureDTOMapper = new FigureDTOMapper();

    public SearchFiguresControllerImpl() {
        // Default constructor
    }

    @Override
    public Iterable<FigureDTO> searchFigures(String categoryQuery, String keywordsQuery) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.CRM_MANAGER, ShodroneRoles.ADMIN);

        final String normalizedCategory = SearchNormalizer.normalizeForSearch(categoryQuery);
        List<String> normalizedKeywords = Collections.emptyList();

        if (keywordsQuery != null && !keywordsQuery.trim().isEmpty()) {
            normalizedKeywords = Arrays.stream(keywordsQuery.split(","))
                    .map(String::trim)
                    .map(SearchNormalizer::normalizeForSearch)
                    .filter(kw -> kw != null && !kw.isEmpty())
                    .collect(Collectors.toList());
        }

        if ((normalizedCategory == null || normalizedCategory.isEmpty()) && normalizedKeywords.isEmpty()) {
            throw new IllegalArgumentException("At least one search criterion (category or keyword) must be provided.");
        }

        Iterable<Figure> figures = figureRepository.findByCriteria(normalizedCategory, normalizedKeywords);

        return StreamSupport.stream(figures.spliterator(), false)
                .map(figureDTOMapper::toDTO)
                .collect(Collectors.toList());
    }

    /**
     * Lists all distinct, normalized category names available in the figure catalogue.
     * This is useful for populating UI elements like dropdowns.
     *
     * @return A list of distinct normalized category names.
     */
    @Override
    public Iterable<FigureCategoryDTO> listAvailableFigureCategories() {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.CRM_COLLABORATOR, ShodroneRoles.CRM_MANAGER, ShodroneRoles.ADMIN);

        Iterable<FigureCategory> categories = categoriaRepository.findAllActive();
        FigureCategoryDTOMapper mapper = new FigureCategoryDTOMapper();
        return mapper.toDTOList(categories);
    }
}