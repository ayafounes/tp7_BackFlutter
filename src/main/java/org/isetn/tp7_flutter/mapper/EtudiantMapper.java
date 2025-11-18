package org.isetn.tp7_flutter.mapper;

import org.isetn.tp7_flutter.dto.EtudiantDTO;
import org.isetn.tp7_flutter.entities.Etudiant;
import org.springframework.stereotype.Component;
import java.text.SimpleDateFormat;

@Component
public class EtudiantMapper {

    private static final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

    public EtudiantDTO toDTO(Etudiant etudiant) {
        if (etudiant == null) return null;

        EtudiantDTO dto = new EtudiantDTO();
        dto.setId(etudiant.getId());
        dto.setNom(etudiant.getNom());
        dto.setPrenom(etudiant.getPrenom());

        if (etudiant.getDateNais() != null) {
            dto.setDateNais(dateFormat.format(etudiant.getDateNais()));
        }

        if (etudiant.getClasse() != null) {
            dto.setClasseId(etudiant.getClasse().getId());
            dto.setCodClass(etudiant.getClasse().getCodClass());
            dto.setNomClass(etudiant.getClasse().getNomClass());
        }

        if (etudiant.getFormation() != null) {
            dto.setFormationId(etudiant.getFormation().getId());
            dto.setNomFormation(etudiant.getFormation().getNom());
        }

        return dto;
    }
}