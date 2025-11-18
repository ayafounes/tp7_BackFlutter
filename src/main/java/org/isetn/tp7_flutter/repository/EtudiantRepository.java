package org.isetn.tp7_flutter.repository;

import org.isetn.tp7_flutter.entities.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EtudiantRepository extends JpaRepository<Etudiant, Integer> {
    List<Etudiant> findByClasseId(Integer classeId);
}