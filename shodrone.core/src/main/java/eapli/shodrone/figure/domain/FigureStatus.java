package eapli.shodrone.figure.domain;

import lombok.Getter;

@Getter
public enum FigureStatus {
    ACTIVE("Active"),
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
