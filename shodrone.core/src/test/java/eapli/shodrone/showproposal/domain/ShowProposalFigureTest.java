package eapli.shodrone.showproposal.domain;

import eapli.shodrone.figure.domain.Figure;
import eapli.shodrone.figure.domain.FigureDroneType;
import eapli.shodrone.figure.domain.FigureStatus;
import eapli.shodrone.drone.domain.DroneModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Map;
import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for ShowProposalFigure entity (US312)
 */
class ShowProposalFigureTest {

    private Figure activeFigure;
    private Figure inactiveFigure;
    private FigureDroneType typeA;
    private FigureDroneType typeB;
    private DroneModel modelA;
    private DroneModel modelB;
    private Map<FigureDroneType, DroneModel> validMapping;

    @BeforeEach
    void setUp() {
        // Dummy objects, replace with your actual constructors/factories
        activeFigure = new Figure(/*...*/, FigureStatus.ACTIVE, /*...*/);
        inactiveFigure = new Figure(/*...*/, FigureStatus.INACTIVE, /*...*/);
        typeA = new FigureDroneType("A");
        typeB = new FigureDroneType("B");
        modelA = new DroneModel("ModelA");
        modelB = new DroneModel("ModelB");
        validMapping = Map.of(typeA, modelA, typeB, modelB);
    }

    // Construction tests
    @Test
    void constructor_validParameters_shouldCreateInstance() {
        ShowProposalFigure spf = new ShowProposalFigure(activeFigure, 0, validMapping);
        assertNotNull(spf);
        assertEquals(activeFigure, spf.getFigure());
        assertEquals(0, spf.getPosition());
        assertEquals(validMapping, spf.getDroneTypeToModelMapping());
    }

    @Test
    void constructor_nullFigure_shouldThrow() {
        assertThrows(NullPointerException.class, () ->
                new ShowProposalFigure(null, 0, validMapping));
    }

    @Test
    void constructor_inactiveFigure_shouldThrow() {
        assertThrows(IllegalArgumentException.class, () ->
                new ShowProposalFigure(inactiveFigure, 0, validMapping));
    }

    @Test
    void constructor_nullMapping_shouldThrow() {
        assertThrows(NullPointerException.class, () ->
                new ShowProposalFigure(activeFigure, 0, null));
    }

    @Test
    void constructor_emptyMapping_shouldThrow() {
        assertThrows(IllegalArgumentException.class, () ->
                new ShowProposalFigure(activeFigure, 0, Map.of()));
    }

    @Test
    void constructor_incompleteMapping_shouldThrow() {
        // Only one type mapped, but figure requires two
        Map<FigureDroneType, DroneModel> incomplete = Map.of(typeA, modelA);
        assertThrows(IllegalArgumentException.class, () ->
                new ShowProposalFigure(activeFigure, 0, incomplete));
    }

    // Value checks
    @Test
    void getFigure_shouldReturnFigure() {
        ShowProposalFigure spf = new ShowProposalFigure(activeFigure, 1, validMapping);
        assertEquals(activeFigure, spf.getFigure());
    }

    @Test
    void getPosition_shouldReturnPosition() {
        ShowProposalFigure spf = new ShowProposalFigure(activeFigure, 2, validMapping);
        assertEquals(2, spf.getPosition());
    }

    @Test
    void getDroneTypeToModelMapping_shouldReturnMapping() {
        ShowProposalFigure spf = new ShowProposalFigure(activeFigure, 0, validMapping);
        assertEquals(validMapping, spf.getDroneTypeToModelMapping());
    }

    // Equality and hashCode
    @Test
    void equals_sameObject_shouldReturnTrue() {
        ShowProposalFigure spf = new ShowProposalFigure(activeFigure, 0, validMapping);
        assertEquals(spf, spf);
    }

    @Test
    void equals_differentObjectSameValues_shouldReturnTrue() {
        ShowProposalFigure spf1 = new ShowProposalFigure(activeFigure, 0, validMapping);
        ShowProposalFigure spf2 = new ShowProposalFigure(activeFigure, 0, validMapping);
        assertEquals(spf1, spf2);
        assertEquals(spf1.hashCode(), spf2.hashCode());
    }

    @Test
    void equals_differentFigure_shouldReturnFalse() {
        Figure anotherFigure = new Figure(/*...*/, FigureStatus.ACTIVE, /*...*/);
        ShowProposalFigure spf1 = new ShowProposalFigure(activeFigure, 0, validMapping);
        ShowProposalFigure spf2 = new ShowProposalFigure(anotherFigure, 0, validMapping);
        assertNotEquals(spf1, spf2);
    }

    @Test
    void equals_differentPosition_shouldReturnFalse() {
        ShowProposalFigure spf1 = new ShowProposalFigure(activeFigure, 0, validMapping);
        ShowProposalFigure spf2 = new ShowProposalFigure(activeFigure, 1, validMapping);
        assertNotEquals(spf1, spf2);
    }

    @Test
    void equals_differentMapping_shouldReturnFalse() {
        Map<FigureDroneType, DroneModel> otherMapping = Map.of(typeA, modelA);
        ShowProposalFigure spf1 = new ShowProposalFigure(activeFigure, 0, validMapping);
        ShowProposalFigure spf2 = new ShowProposalFigure(activeFigure, 0, otherMapping);
        assertNotEquals(spf1, spf2);
    }
}