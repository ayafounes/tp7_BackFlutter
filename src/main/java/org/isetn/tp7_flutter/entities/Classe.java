package org.isetn.tp7_flutter.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Classe {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(unique = true, length = 50)
    private String codClass;

    private Integer nbreEtud;

    private String nomClass;

    @OneToMany(mappedBy = "classe", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Etudiant> etudiants;

    @OneToMany(mappedBy = "classe", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Matiere> matieres;
}