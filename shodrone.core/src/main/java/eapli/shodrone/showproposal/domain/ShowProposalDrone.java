package eapli.shodrone.showproposal.domain;

import eapli.framework.domain.model.DomainEntity;
import eapli.framework.validations.Preconditions;
import eapli.shodrone.drone.domain.DroneModel;
import jakarta.persistence.*;
import lombok.Getter;

import java.util.Objects;

/**
 * The type Show proposal drone.
 */
@Getter
@Entity
public class ShowProposalDrone implements DomainEntity<Long> {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "show_proposal_id", nullable = false)
    private ShowProposal showProposal;

    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    @JoinColumn(name = "drone_model_name", nullable = false)
    private DroneModel droneModel;

    @Column(nullable = false)
    private int quantity;

    /**
     * Instantiates a new Show proposal drone.
     */
    protected ShowProposalDrone() {
        // for JPA
    }

    /**
     * Instantiates a new Show proposal drone.
     *
     * @param showProposal the show proposal
     * @param droneModel   the drone model
     * @param quantity     the quantity
     */
    public ShowProposalDrone(ShowProposal showProposal, DroneModel droneModel, int quantity) {
        Preconditions.noneNull(showProposal, droneModel);
        Preconditions.ensure(quantity > 0, "Quantity must be positive");
        this.showProposal = showProposal;
        this.droneModel = droneModel;
        this.quantity = quantity;
    }

    /**
     * Update quantity.
     *
     * @param newQuantity the new quantity
     */
    public void updateQuantity(int newQuantity) {
        Preconditions.ensure(newQuantity > 0, "New quantity must be positive");
        this.quantity = newQuantity;
    }

    @Override
    public boolean sameAs(Object other) {
        if (!(other instanceof ShowProposalDrone that)) {
            return false;
        }
        if (this == that) {
            return true;
        }
        return Objects.equals(showProposal, that.showProposal) &&
                Objects.equals(droneModel, that.droneModel);
    }

    @Override
    public Long identity() {
        return this.id;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ShowProposalDrone that = (ShowProposalDrone) o;
        // If IDs are available and non-null, prefer ID-based equality for persisted entities
        if (this.id != null && that.id != null) {
            return Objects.equals(this.id, that.id);
        }
        // Fallback to business key equality if IDs are not set (e.g., before persistence)
        return Objects.equals(showProposal, that.showProposal) &&
                Objects.equals(droneModel, that.droneModel);
    }

    @Override
    public int hashCode() {
        // Prefer ID for hashCode if available
        if (this.id != null) {
            return Objects.hash(this.id);
        }
        return Objects.hash(showProposal, droneModel);
    }
}
