package eapli.shodrone.show.services;

import eapli.shodrone.showproposal.domain.ShowProposal;

/**
 * Service interface for generating show DSL from show proposals.
 * This service is responsible for converting a show proposal with its figures
 * into a high-level show DSL description that can later be used to generate
 * drone-specific code.
 */
public interface ShowDSLGeneratorService {

    /**
     * Generates a high-level show DSL description from a show proposal.
     * The generated DSL includes:
     * - Show metadata (description, time, duration, drone count, etc.)
     * - Drone type declarations mapped to actual drone models
     * - Figure sequence with proper ordering and mappings
     * - Transition elements between figures
     * - Finish configuration
     *
     * @param showProposal the show proposal containing figures and drone mappings
     * @return the generated show DSL as a string
     * @throws IllegalArgumentException if the proposal is invalid or contains invalid figures
     * @throws IllegalStateException    if consecutive duplicate figures are found
     */
    String generateShowDSL(ShowProposal showProposal);

    /**
     * Validates that a show proposal can be used to generate a valid show DSL.
     * Checks for:
     * - Active figures only
     * - No consecutive duplicate figures
     * - Complete drone type mappings
     * - Valid figure sequence
     *
     * @param showProposal the show proposal to validate
     * @throws IllegalArgumentException if validation fails
     */
    void validateShowProposal(ShowProposal showProposal);
}
