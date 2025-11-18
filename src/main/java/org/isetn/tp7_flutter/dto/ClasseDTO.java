package org.isetn.tp7_flutter.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClasseDTO {
    private Integer id;
    private String codClass;
    private Integer nbreEtud;
    private String nomClass;
}