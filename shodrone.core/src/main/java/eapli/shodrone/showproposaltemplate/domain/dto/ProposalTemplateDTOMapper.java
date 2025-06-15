package eapli.shodrone.showproposaltemplate.domain.dto;


import eapli.shodrone.showproposaltemplate.domain.ProposalTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

/**
 * The type Proposal template dto mapper.
 */
public class ProposalTemplateDTOMapper {

    /**
     * To dto proposal template dto.
     *
     * @param template the template
     * @return the proposal template dto
     */
    public ProposalTemplateDTO toDTO(ProposalTemplate template) {
        if (template == null) {
            return null;
        }
        return new ProposalTemplateDTO(
                template.identity().name(),
                template.description(),
                template.content().content(),
                template.language(),
                template.type()
        );
    }

    /**
     * To dto list list.
     *
     * @param templates the templates
     * @return the list
     */
    public List<ProposalTemplateDTO> toDTOList(Iterable<ProposalTemplate> templates) {
        if (templates == null) {
            return new ArrayList<>();
        }
        return StreamSupport.stream(templates.spliterator(), false)
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
}