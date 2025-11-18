package org.isetn.tp7_flutter.mapper;

import org.isetn.tp7_flutter.dto.MatiereDTO;
import org.isetn.tp7_flutter.entities.Matiere;
import org.springframework.stereotype.Component;
import java.text.SimpleDateFormat;

@Component
public class MatiereMapper {

    public MatiereDTO toDTO(Matiere matiere) {
        if (matiere == null) return null;

        MatiereDTO dto = new MatiereDTO();
        dto.setId(matiere.getId());
        dto.setNomMatiere(matiere.getNomMatiere());
        dto.setNbreHeure(matiere.getNbreHeure());
        dto.setCoefficient(matiere.getCoefficient());

        if (matiere.getClasse() != null) {
            dto.setClasseId(matiere.getClasse().getId());
            dto.setCodClass(matiere.getClasse().getCodClass());
            dto.setNomClass(matiere.getClasse().getNomClass());
        }

        return dto;
    }
}