package org.formation.projet_aziaka_christian.adapter.in.web.mapper;

import org.formation.projet_aziaka_christian.adapter.in.web.dto.AdvisorDTO;
import org.formation.projet_aziaka_christian.domain.model.Advisor;

public class AdvisorMapper {

    public static AdvisorDTO toDTO(Advisor advisor) {
        AdvisorDTO dto = new AdvisorDTO();
        dto.setId(advisor.getId());
        dto.setName(advisor.getName());
        return dto;
    }
}
