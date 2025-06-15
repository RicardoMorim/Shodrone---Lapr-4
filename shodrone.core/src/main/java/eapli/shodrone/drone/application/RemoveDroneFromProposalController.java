package eapli.shodrone.drone.application;

import eapli.shodrone.showproposal.domain.dto.ShowProposalDTO;

/**
 * The interface Remove drone from proposal controller.
 */
public interface RemoveDroneFromProposalController {

    /**
     * Lista todas as propostas que estão no estado PENDING, das quais os drones podem ser removidos.
     *
     * @return um iterável de ShowProposalDTOs.
     */
    Iterable<ShowProposalDTO> listPendingProposals();

    /**
     * Remove uma quantidade especificada de um modelo de drone de uma dada proposta.
     *
     * @param proposalId       o ID da proposta.
     * @param droneModelName   o nome do modelo de drone a remover.
     * @param quantityToRemove o número de drones desse modelo a remover.
     * @return o ShowProposalDTO atualizado.
     * @throws IllegalArgumentException se as entradas forem inválidas (ex: quantidade <= 0, proposta/modelo não encontrado, quantidade a remover excede a atual).
     * @throws IllegalStateException    se a proposta não estiver num estado modificável.
     */
    ShowProposalDTO removeDroneQuantityFromProposal(Long proposalId, String droneModelName, int quantityToRemove)
            throws IllegalArgumentException, IllegalStateException;

    /**
     * Obtém os detalhes de uma proposta específica.
     * Útil para atualizar informações da proposta na UI.
     *
     * @param proposalId o ID da proposta.
     * @return o ShowProposalDTO.
     * @throws IllegalArgumentException se a proposta não for encontrada.
     */
    ShowProposalDTO getProposalDetails(Long proposalId) throws IllegalArgumentException;
}