package eapli.shodrone.showproposaltemplate.services;


import eapli.framework.application.ApplicationService;
import eapli.shodrone.showproposaltemplate.domain.dto.ProposalTemplateDTO;

import java.util.List;
import java.util.Optional;

/**
 * Serviço de aplicação para gerenciamento de templates de proposta.
 * <p>
 * <p>
 * Fornece operações para registrar, listar, recuperar detalhes e atualizar templates.
 */
@ApplicationService
public interface ProposalTemplateManagementService {

    /**
     * Registra um novo template de proposta.
     *
     * @param dto Os dados do template a ser registrado
     * @return O DTO do template registrado
     * @throws IllegalArgumentException Se os dados do template forem inválidos
     * @throws IllegalStateException    Se já existir um template com o mesmo nome
     */
    ProposalTemplateDTO registerTemplate(ProposalTemplateDTO dto);

    /**
     * Lista todos os templates de proposta disponíveis.
     *
     * @return Uma lista de DTOs representando os templates
     */
    List<ProposalTemplateDTO> listTemplates();

    /**
     * Recupera os detalhes de um template específico.
     *
     * @param templateNameString O nome do template a ser recuperado
     * @return Um Optional contendo o DTO do template, se encontrado
     */
    Optional<ProposalTemplateDTO> getTemplateDetails(String templateNameString);

    /**
     * Atualiza um template existente.
     *
     * @param templateNameString O nome do template a ser atualizado
     * @param dto                Os novos dados do template
     * @return O DTO do template atualizado
     * @throws IllegalArgumentException Se os dados do template forem inválidos ou o template não for encontrado
     */
    ProposalTemplateDTO updateTemplate(String templateNameString, ProposalTemplateDTO dto);


}