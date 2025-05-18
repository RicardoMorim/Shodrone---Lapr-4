package eapli.shodrone.showProposal.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;
import lombok.EqualsAndHashCode;

/**
 * The type Exclusivity contract.
 */
@Embeddable
@EqualsAndHashCode
public class ExclusivityContract implements ValueObject {
    private String contractDetails;

    /**
     * Instantiates a new Exclusivity contract.
     */
    protected ExclusivityContract() {
        // for ORM
    }

    /**
     * Instantiates a new Exclusivity contract.
     *
     * @param contractDetails the contract details
     */
    public ExclusivityContract(String contractDetails) {
        Preconditions.nonEmpty(contractDetails, "Exclusivity contract details cannot be empty.");
        this.contractDetails = contractDetails;
    }

    /**
     * Value of exclusivity contract.
     *
     * @param contractDetails the contract details
     * @return the exclusivity contract
     */
    public static ExclusivityContract valueOf(String contractDetails) {
        return new ExclusivityContract(contractDetails);
    }

    /**
     * Value string.
     *
     * @return the string
     */
    public String value() {
        return contractDetails;
    }

    @Override
    public String toString() {
        return contractDetails;
    }
}