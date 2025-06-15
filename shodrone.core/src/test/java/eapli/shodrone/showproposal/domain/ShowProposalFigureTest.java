package eapli.shodrone.showproposal.domain;

import eapli.shodrone.figure.domain.Figure;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ShowProposalFigureTest {

    private Figure activeFigure;
    private Figure inactiveFigure;
    private Map<String, String> validMapping;

    @BeforeEach
    void setUp() {
        activeFigure = mock(Figure.class);
        when(activeFigure.isActive()).thenReturn(true);

        inactiveFigure = mock(Figure.class);
        when(inactiveFigure.isActive()).thenReturn(false);

        validMapping = Map.of("TYPE1", "MODEL1", "TYPE2", "MODEL2");
    }

    @Test
    void constructor_validParameters_shouldCreateInstance() {
        ShowProposalFigure spf = new ShowProposalFigure(activeFigure, 1, validMapping);
        assertNotNull(spf);
        assertEquals(activeFigure, spf.getFigure());
        assertEquals(1, spf.getPosition());
        assertEquals(validMapping, spf.getDroneTypeToModelMapping());
    }

    @Test
    void constructor_nullFigure_shouldThrow() {
        assertThrows(IllegalArgumentException.class, () ->
                new ShowProposalFigure(null, 0, validMapping));
    }

    @Test
    void constructor_inactiveFigure_shouldThrow() {
        assertThrows(IllegalArgumentException.class, () ->
                new ShowProposalFigure(inactiveFigure, 0, validMapping));
    }

    @Test
    void constructor_nullMapping_shouldThrow() {
        assertThrows(IllegalArgumentException.class, () ->
                new ShowProposalFigure(activeFigure, 0, null));
    }

    @Test
    void constructor_emptyMapping_shouldThrow() {
        assertThrows(IllegalArgumentException.class, () ->
                new ShowProposalFigure(activeFigure, 0, Map.of()));
    }

    @Test
    void valueOf_shouldReturnEquivalentInstance() {
        ShowProposalFigure spf1 = new ShowProposalFigure(activeFigure, 2, validMapping);
        ShowProposalFigure spf2 = ShowProposalFigure.valueOf(activeFigure, 2, validMapping);
        assertEquals(spf1, spf2);
    }

    @Test
    void setShowProposal_shouldSetReference() {
        ShowProposalFigure spf = new ShowProposalFigure(activeFigure, 1, validMapping);
        ShowProposal proposal = mock(ShowProposal.class);
        spf.setShowProposal(proposal);
        assertEquals(proposal, spf.getShowProposal());
    }
}
