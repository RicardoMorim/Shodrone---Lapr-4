package eapli.shodrone.figurecategory.domain.dto;

import eapli.framework.representations.dto.DTO;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Objects;

/**
 * The type Figure category dto.
 */
@DTO
@AllArgsConstructor
@Getter
public class FigureCategoryDTO {
    /**
     * The Code.
     */
    public final String code;
    /**
     * The Name.
     */
    public final String name;
    /**
     * The Description.
     */
    public final String description;
    /**
     * The Status.
     */
    public final String status;
    /**
     * The Creation date.
     */
    public final String creationDate;
    /**
     * The Status alteration date.
     */
    public final String statusAlterationDate;
    @Override
    public String toString() { // Simple toString for debugging or if used directly in some contexts
        return String.format("Code: %s, Name: %s, Status: %s, FigureDescription: %s", code, name, status, description);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        FigureCategoryDTO that = (FigureCategoryDTO) o;
        return Objects.equals(code, that.code) &&
                Objects.equals(name, that.name) &&
                Objects.equals(description, that.description) &&
                Objects.equals(status, that.status) &&
                Objects.equals(creationDate, that.creationDate) &&
                Objects.equals(statusAlterationDate, that.statusAlterationDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code, name, description, status, creationDate, statusAlterationDate);
    }

}