package eapli.shodrone.figurecategory.domain.dto;

import eapli.framework.representations.dto.DTO;
import lombok.AllArgsConstructor;
import lombok.Getter;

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
        return String.format("Code: %s, Name: %s, Status: %s, Description: %s", code, name, status, description);
    }
}