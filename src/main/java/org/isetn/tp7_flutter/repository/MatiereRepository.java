package org.isetn.tp7_flutter.repository;

import org.isetn.tp7_flutter.entities.Matiere;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MatiereRepository extends JpaRepository<Matiere, Integer> {
    List<Matiere> findByClasseId(Integer classeId);
}