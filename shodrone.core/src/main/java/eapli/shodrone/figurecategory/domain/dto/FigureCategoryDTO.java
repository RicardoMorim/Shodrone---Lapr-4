package eapli.shodrone.figurecategory.domain.dto;

import eapli.framework.representations.dto.DTO;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Objects;

@DTO
@AllArgsConstructor
@Getter
public class FigureCategoryDTO {
    public final String code;
    public final String name;
    public final String description;
    public final String status;
    public final String creationDate;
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