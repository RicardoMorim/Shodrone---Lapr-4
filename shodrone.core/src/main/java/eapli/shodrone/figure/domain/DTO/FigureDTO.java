package eapli.shodrone.figure.domain.DTO;

import eapli.framework.representations.dto.DTO;
import eapli.shodrone.figure.domain.FigureCode;
import eapli.shodrone.figure.domain.FigureType;

@DTO
@SuppressWarnings("squid:S1067") // Suppress "Expressions should not be too complex" for the constructor if many fields
public class FigureDTO {

    public final FigureCode code;
    public final String description;
    public final FigureType type;
    public final boolean isActive;
    public final boolean isPublic;


    /**
     * Constructor for FigureDTO.
     *
     * @param code        The code of the figure.
     * @param description The description of the figure.
     * @param type        The type of the figure.
     * @param isActive    Whether the figure is active.
     * @param isPublic    Whether the figure is public (not exclusive to a customer).
     */
    public FigureDTO(final FigureCode code, final String description, final FigureType type, final boolean isActive, final boolean isPublic) {
        this.code = code;
        this.description = description;
        this.type = type;
        this.isActive = isActive;
        this.isPublic = isPublic;
    }

    @Override
    public String toString() {
        // A simple toString for basic representation, the DTOPrinter will handle detailed console formatting.
        return String.format("Code: %s, Desc: %s, Type: %s, Active: %s, Public: %s",
                code, description, type, isActive, isPublic);
    }
}