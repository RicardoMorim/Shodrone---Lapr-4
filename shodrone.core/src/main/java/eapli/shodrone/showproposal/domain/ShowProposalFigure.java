package eapli.shodrone.showproposal.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.shodrone.figure.domain.Figure;
import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;

import java.util.Map;

/**
 * The type Show proposal figure.
 */
@Entity
@Table(name = "show_proposal_figure")
@EqualsAndHashCode
@Getter
public class ShowProposalFigure implements ValueObject {
    @Version
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    private Figure figure;

    private int position;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "show_proposal_id")
    private ShowProposal showProposal;

    // Example: mapping from drone type (String or enum) to drone model (String or entity
    @ElementCollection
    @CollectionTable(name = "show_proposal_figure_mapping", joinColumns = @JoinColumn(name = "show_proposal_figure_id"))
    @MapKeyColumn(name = "drone_type")
    @Column(name = "drone_model")
    private Map<String, String> droneTypeToModelMapping;

    /**
     * Instantiates a new Show proposal figure.
     */
    protected ShowProposalFigure() {
        // for ORM
    }

    /**
     * Instantiates a new Show proposal figure.
     *
     * @param figure                  the figure
     * @param position                the position
     * @param droneTypeToModelMapping the drone type to model mapping
     */
    public ShowProposalFigure(Figure figure, int position, Map<String, String> droneTypeToModelMapping) {
        if (figure == null || !figure.isActive())
            throw new IllegalArgumentException("Figure must be active.");
        if (droneTypeToModelMapping == null || droneTypeToModelMapping.isEmpty())
            throw new IllegalArgumentException("Mapping must be complete.");

        this.figure = figure;
        this.position = position;
        this.droneTypeToModelMapping = droneTypeToModelMapping;
    }

    /**
     * Value of show proposal figure.
     *
     * @param figure                  the figure
     * @param position                the position
     * @param droneTypeToModelMapping the drone type to model mapping
     * @return the show proposal figure
     */
    public static ShowProposalFigure valueOf(final Figure figure, final int position, final Map<String, String> droneTypeToModelMapping) {
        return new ShowProposalFigure(figure, position, droneTypeToModelMapping);
    }

    /**
     * Sets show proposal.
     *
     * @param showProposal the show proposal
     */
    public void setShowProposal(ShowProposal showProposal) {
        this.showProposal = showProposal;
    }

}