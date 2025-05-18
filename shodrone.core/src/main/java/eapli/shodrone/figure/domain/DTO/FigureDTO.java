package eapli.shodrone.figure.domain.DTO;

import eapli.framework.representations.dto.DTO;
import eapli.shodrone.customer.domain.Customer;
import eapli.shodrone.figure.domain.*;
import eapli.shodrone.figurecategory.domain.dto.FigureCategoryDTO;
import eapli.shodrone.shodroneusermanagement.domain.ShodroneUser;

import java.util.Objects;
import java.util.Set;

@DTO
public class FigureDTO {

    public final FigureCode code;
    public final FigureDescription figureDescription;
    public final FigureType type;
    public final boolean isActive;
    public final boolean isPublic;
    public final FigureCategoryDTO category;
    public final Set<Keyword> keywords;
    public final DSLCode dslCode;
    public final DSLVersion dslVersion;
    public final ShodroneUser designer;
    public final Customer exclusiveCustomer;
    public final FigureStatus status;


    /**
     * Constructor for FigureDTO.
     *
     * @param code        The code of the figure.
     * @param figureDescription The figureDescription of the figure.
     * @param type        The type of the figure.
     * @param isActive    Whether the figure is active.
     * @param isPublic    Whether the figure is public (not exclusive to a customer).
     */
    public FigureDTO(final FigureCode code, final FigureDescription figureDescription, final FigureType type, final boolean isActive, final boolean isPublic,
                     final Set<Keyword> keywords, final FigureCategoryDTO category, DSLCode dslCode, DSLVersion dslVersion, ShodroneUser designer, Customer exclusiveCustomer, FigureStatus status) {
        this.code = code;
        this.figureDescription = figureDescription;
        this.type = type;
        this.isActive = isActive;
        this.isPublic = isPublic;
        this.keywords = keywords;
        this.category = category;
        this.dslCode = dslCode;
        this.dslVersion = dslVersion;
        this.designer = designer;
        this.exclusiveCustomer = exclusiveCustomer; // might be null if public
        this.status = status;

    }

    @Override
    public String toString() {
        // A simple toString for basic representation, the DTOPrinter will handle detailed console formatting.
        return String.format("Code: %s, Desc: %s, Type: %s, Active: %s, Public: %s, Keywords: %s, Category: %s",
                code, figureDescription, type, isActive, isPublic, keywords, category);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;

        if (obj == null || getClass() != obj.getClass()) return false;

        FigureDTO that = (FigureDTO) obj;

        return isActive == that.isActive &&
                isPublic == that.isPublic &&
                Objects.equals(code, that.code) &&
                Objects.equals(figureDescription, that.figureDescription) &&
                Objects.equals(type, that.type) &&
                Objects.equals(keywords, that.keywords) &&
                Objects.equals(category, that.category) &&
                Objects.equals(dslCode, that.dslCode) &&
                Objects.equals(dslVersion, that.dslVersion) &&
                Objects.equals(designer, that.designer) &&
                Objects.equals(exclusiveCustomer, that.exclusiveCustomer) &&
                Objects.equals(status, that.status);
    }


    @Override
    public int hashCode() {
        return Objects.hash(code, figureDescription, type, isActive, isPublic, keywords, category, dslCode, dslVersion, designer, exclusiveCustomer, status);
    }
}