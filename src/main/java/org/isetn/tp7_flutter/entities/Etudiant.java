package org.isetn.tp7_flutter.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Etudiant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nom;

    private String prenom;

    @Temporal(TemporalType.DATE)
    private Date dateNais;

    @ManyToOne
    @JoinColumn(name = "classe_cod_class")
    private Classe classe;

    @ManyToOne
    @JoinColumn(name = "formation_id")
    private Formation formation;
}