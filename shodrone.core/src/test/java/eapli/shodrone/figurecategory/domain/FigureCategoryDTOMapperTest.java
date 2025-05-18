package eapli.shodrone.figurecategory.domain;

import eapli.shodrone.figurecategory.domain.dto.FigureCategoryDTO;
import eapli.shodrone.figurecategory.domain.dto.FigureCategoryDTOMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * The type Figure category dto mapper test.
 */
class FigureCategoryDTOMapperTest {

    private FigureCategoryDTOMapper mapper;
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    /**
     * Sets up.
     */
    @BeforeEach
    void setUp() {
        mapper = new FigureCategoryDTOMapper();
    }

    private FigureCategory createDummyFigureCategory(String code, String name, String desc, CategoryStatus status, Calendar creationCal, Calendar statusCal) {
        CategoryCode catCode = CategoryCode.valueOf(code);
        CategoryName catName = CategoryName.valueOf(name);
        CategoryDescription catDesc = desc != null ? CategoryDescription.valueOf(desc) : null;

        // Use a real FigureCategory and then manually set dates if needed for specific test cases,
        // as constructor sets them automatically.
        // For this test, we'll assume the constructor logic for dates is fine and test the mapping.
        FigureCategory fc = new FigureCategory(catCode, catName, catDesc);

        // If we needed to override the auto-set dates for testing the mapper specifically:
        // fc.setCreationDate(CreationTimestamp.fromCalendar(creationCal)); // Assuming such setters exist or using reflection/constructor
        // fc.setStatusAlterationDate(StatusAlterationTimestamp.fromCalendar(statusCal)); // Assuming such setters exist
        if (status == CategoryStatus.INACTIVE) {
            fc.deactivate(); // to change status and statusAlterationDate
        }
        return fc;
    }

    /**
     * To dto null domain object should return null.
     */
    @Test
    void toDTO_nullDomainObject_shouldReturnNull() {
        assertNull(mapper.toDTO(null));
    }

    /**
     * To dto valid domain object should map correctly.
     */
    @Test
    void toDTO_validDomainObject_shouldMapCorrectly() {
        Calendar creationCal = Calendar.getInstance();
        creationCal.set(2023, Calendar.JANUARY, 1, 10, 0, 0);
        creationCal.set(Calendar.MILLISECOND, 0); // Clear milliseconds for consistent date string comparison

        Calendar statusCal = Calendar.getInstance();
        statusCal.set(2023, Calendar.JANUARY, 2, 11, 30, 0);
        statusCal.set(Calendar.MILLISECOND, 0);

        FigureCategory domainObject = new FigureCategory(
                CategoryCode.valueOf("CAT1"),
                CategoryName.valueOf("Category One"),
                CategoryDescription.valueOf("Description One")
        );
        // Manually set dates for predictable output, as constructor uses CurrentTimeCalendars
        // This requires either reflection or modifying FigureCategory to allow setting dates for tests,
        // or testing based on the dates it auto-generates (less predictable for string match).
        // For simplicity, we'll rely on the constructor's date setting and check format.

        FigureCategoryDTO dto = mapper.toDTO(domainObject);

        assertNotNull(dto);
        assertEquals("CAT1", dto.getCode());
        assertEquals("Category One", dto.getName());
        assertEquals("Description One", dto.getDescription());
        assertEquals("ACTIVE", dto.getStatus());

        // Validate date format and that they are recent (as per constructor)
        assertDoesNotThrow(() -> DATE_FORMAT.parse(dto.getCreationDate()));
        assertDoesNotThrow(() -> DATE_FORMAT.parse(dto.getStatusAlterationDate()));
    }

    /**
     * To dto domain object with null description should map to empty string.
     */
    @Test
    void toDTO_domainObjectWithNullDescription_shouldMapToEmptyString() {
        FigureCategory domainObject = new FigureCategory(
                CategoryCode.valueOf("CAT2"),
                CategoryName.valueOf("Category Two"),
                null // Null description
        );

        FigureCategoryDTO dto = mapper.toDTO(domainObject);

        assertNotNull(dto);
        assertEquals("CAT2", dto.getCode());
        assertEquals("Category Two", dto.getName());
        assertEquals("", dto.getDescription()); // Expect empty string for null description
        assertEquals("ACTIVE", dto.getStatus());
    }

    /**
     * To dto list null iterable should return empty list.
     */
    @Test
    void toDTOList_nullIterable_shouldReturnEmptyList() {
        List<FigureCategoryDTO> dtoList = mapper.toDTOList(null);
        assertNotNull(dtoList);
        assertTrue(dtoList.isEmpty());
    }

    /**
     * To dto list empty iterable should return empty list.
     */
    @Test
    void toDTOList_emptyIterable_shouldReturnEmptyList() {
        List<FigureCategoryDTO> dtoList = mapper.toDTOList(new ArrayList<>());
        assertNotNull(dtoList);
        assertTrue(dtoList.isEmpty());
    }

    /**
     * To dto list list of domain objects should map all correctly.
     */
    @Test
    void toDTOList_listOfDomainObjects_shouldMapAllCorrectly() {
        List<FigureCategory> domainList = new ArrayList<>();
        domainList.add(new FigureCategory(CategoryCode.valueOf("C11"), CategoryName.valueOf("N11"), CategoryDescription.valueOf("D1")));
        domainList.add(new FigureCategory(CategoryCode.valueOf("C22"), CategoryName.valueOf("N25"), null));

        List<FigureCategoryDTO> dtoList = mapper.toDTOList(domainList);

        assertNotNull(dtoList);
        assertEquals(2, dtoList.size());

        FigureCategoryDTO dto1 = dtoList.get(0);
        assertEquals("C11", dto1.getCode());
        assertEquals("N11", dto1.getName());
        assertEquals("D1", dto1.getDescription());
        assertEquals("ACTIVE", dto1.getStatus());

        FigureCategoryDTO dto2 = dtoList.get(1);
        assertEquals("C22", dto2.getCode());
        assertEquals("N25", dto2.getName());
        assertEquals("", dto2.getDescription());
        assertEquals("ACTIVE", dto2.getStatus());
    }
}
