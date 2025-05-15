package eapli.shodrone.showProposal.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;
import lombok.EqualsAndHashCode;

@Embeddable
@EqualsAndHashCode
public class ExclusivityContract implements ValueObject {
    private String contractDetails;

    protected ExclusivityContract() {
        // for ORM
    }

    public ExclusivityContract(String contractDetails) {
        Preconditions.nonEmpty(contractDetails, "Exclusivity contract details cannot be empty.");
        this.contractDetails = contractDetails;
    }

    public static ExclusivityContract valueOf(String contractDetails) {
        return new ExclusivityContract(contractDetails);
    }

    public String value() {
        return contractDetails;
    }

    @Override
    public String toString() {
        return contractDetails;
    }
}