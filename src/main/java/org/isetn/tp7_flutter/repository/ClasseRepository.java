package org.isetn.tp7_flutter.repository;

import org.isetn.tp7_flutter.entities.Classe;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClasseRepository extends JpaRepository<Classe, Integer> {
    Classe findByCodClass(String codClass);
}