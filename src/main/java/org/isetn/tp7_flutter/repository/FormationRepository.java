package org.isetn.tp7_flutter.repository;

import org.isetn.tp7_flutter.entities.Formation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FormationRepository extends JpaRepository<Formation, Integer> {
}