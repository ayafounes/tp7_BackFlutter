package org.isetn.tp7_flutter.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EtudiantDTO {
    private Integer id;
    private String nom;
    private String prenom;
    private String dateNais; // Format: "yyyy-MM-dd"

    // Info de la classe
    private Integer classeId;
    private String codClass;
    private String nomClass;

    // Info de la formation
    private Integer formationId;
    private String nomFormation;
}