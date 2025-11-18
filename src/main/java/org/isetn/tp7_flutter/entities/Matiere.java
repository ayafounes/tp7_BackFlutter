package org.isetn.tp7_flutter.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Matiere {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nomMatiere;

    private Integer nbreHeure;

    private Double coefficient;

    @ManyToOne
    @JoinColumn(name = "classe_id")
    private Classe classe;
}