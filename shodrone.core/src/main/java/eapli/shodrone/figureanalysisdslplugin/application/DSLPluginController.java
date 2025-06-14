package eapli.shodrone.figureanalysisdslplugin.application;

import eapli.shodrone.figureanalysisdslplugin.domain.dto.DSLValidationResultDTO;

/**
 * Controller interface for DSL Plugin management operations.
 * Defines the contract for deploying, activating, and testing DSL plugins.
 */
public interface DSLPluginController {

    /**
     * Tests DSL code against the plugin's grammar.
     *
     * @param dslCode  the DSL code to test
     * @return validation result containing errors, warnings, and parsed data
     * @throws IllegalArgumentException if the plugin is not found or not active
     */
    DSLValidationResultDTO testDSLCode(String dslCode);

}