package org.isetn.tp7_flutter.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MatiereDTO {
    private Integer id;
    private String nomMatiere;
    private Integer nbreHeure;
    private Double coefficient;

    // Info de la classe
    private Integer classeId;
    private String codClass;
    private String nomClass;
}