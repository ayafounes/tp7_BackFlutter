package org.isetn.tp7_flutter.mapper;

import org.isetn.tp7_flutter.dto.ClasseDTO;
import org.isetn.tp7_flutter.entities.Classe;
import org.springframework.stereotype.Component;

@Component
public class ClasseMapper {

    public ClasseDTO toDTO(Classe classe) {
        if (classe == null) return null;

        ClasseDTO dto = new ClasseDTO();
        dto.setId(classe.getId());
        dto.setCodClass(classe.getCodClass());
        dto.setNbreEtud(classe.getNbreEtud());
        dto.setNomClass(classe.getNomClass());
        return dto;
    }

    public Classe toEntity(ClasseDTO dto) {
        if (dto == null) return null;

        Classe classe = new Classe();
        classe.setId(dto.getId());
        classe.setCodClass(dto.getCodClass());
        classe.setNbreEtud(dto.getNbreEtud());
        classe.setNomClass(dto.getNomClass());
        return classe;
    }
}