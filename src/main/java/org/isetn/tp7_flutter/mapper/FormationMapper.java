package org.isetn.tp7_flutter.mapper;

import org.isetn.tp7_flutter.dto.FormationDTO;
import org.isetn.tp7_flutter.entities.Formation;
import org.springframework.stereotype.Component;

@Component
public class FormationMapper {

    public FormationDTO toDTO(Formation formation) {
        if (formation == null) return null;

        FormationDTO dto = new FormationDTO();
        dto.setId(formation.getId());
        dto.setNom(formation.getNom());
        dto.setDuree(formation.getDuree());
        return dto;
    }

    public Formation toEntity(FormationDTO dto) {
        if (dto == null) return null;

        Formation formation = new Formation();
        formation.setId(dto.getId());
        formation.setNom(dto.getNom());
        formation.setDuree(dto.getDuree());
        return formation;
    }
}