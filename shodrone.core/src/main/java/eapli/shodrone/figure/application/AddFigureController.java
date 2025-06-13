package eapli.shodrone.figure.application;

import eapli.shodrone.figure.domain.DTO.FigureDTO;
import eapli.shodrone.figure.domain.FigureType;

import java.util.Set;

/**
 * The interface Add figure controller.
 */
public interface AddFigureController {
    /**
     * Adds a new figure to the catalogue.
     *
     * @param code                   The unique code for the figure.
     * @param description            The figureDescription of the figure.
     * @param categoryCodeStr        The category of the figure.
     * @param keywords               A set of keywords for the figure.
     * @param dslCode                The DSL code defining the figure.
     * @param dslVersion             The version of the DSL.
     * @param figureType             The type of the figure (STATIC or DYNAMIC).
     * @param isPublic               True if the figure is public, false if exclusive.
     * @param exclusiveToCustomerVat The VAT number of the customer if the figure is exclusive (can be null if public).
     * @return FigureDTO of the newly created figure.
     * @throws IllegalArgumentException                                        if any input data is invalid (e.g., empty, format error, customer VAT not found for exclusive).
     * @throws eapli.framework.domain.repositories.IntegrityViolationException if the figure code already exists.
     */
    FigureDTO addFigure(String code, String description, String categoryCodeStr, Set<String> keywords,
                        String dslCode, String dslVersion, FigureType figureType,
                        boolean isPublic, String exclusiveToCustomerVat);

    /**
     * Adds a new figure to the catalogue with DSL code loaded from file.
     *
     * @param code                   The unique code for the figure.
     * @param description            The description of the figure.
     * @param categoryCodeStr        The category of the figure.
     * @param keywords               A set of keywords for the figure.
     * @param dslFilePath            Path to file containing DSL code.
     * @param dslVersion             The version of the DSL.
     * @param figureType             The type of the figure (STATIC or DYNAMIC).
     * @param isPublic               True if the figure is public, false if exclusive.
     * @param exclusiveToCustomerVat The VAT number of the customer if the figure is exclusive.
     * @return FigureDTO of the newly created figure.
     * @throws IllegalArgumentException if DSL validation fails or file cannot be read.
     */
    FigureDTO addFigureFromFile(String code, String description, String categoryCodeStr, Set<String> keywords,
                                String dslFilePath, String dslVersion, FigureType figureType,
                                boolean isPublic, String exclusiveToCustomerVat);
}