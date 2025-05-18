package eapli.shodrone.figure.domain;

import lombok.Getter;

/**
 * The enum Figure status.
 */
@Getter
public enum FigureStatus {
    /**
     * Active figure status.
     */
    ACTIVE("Active"),
    /**
     * Inactive figure status.
     */
    INACTIVE("Inactive");

    private final String status;

    FigureStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return status;
    }
}
