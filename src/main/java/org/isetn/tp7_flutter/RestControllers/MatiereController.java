package org.isetn.tp7_flutter.RestControllers;

import org.isetn.tp7_flutter.dto.MatiereDTO;
import org.isetn.tp7_flutter.entities.Matiere;
import org.isetn.tp7_flutter.entities.Classe;
import org.isetn.tp7_flutter.mapper.MatiereMapper;
import org.isetn.tp7_flutter.repository.MatiereRepository;
import org.isetn.tp7_flutter.repository.ClasseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/matieres")
public class MatiereController {

    @Autowired
    private MatiereRepository matiereRepository;

    @Autowired
    private ClasseRepository classeRepository;

    @Autowired
    private MatiereMapper matiereMapper;

    @GetMapping
    public List<MatiereDTO> getAllMatieres() {
        return matiereRepository.findAll().stream()
                .map(matiereMapper::toDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public MatiereDTO getMatiereById(@PathVariable Integer id) {
        Matiere matiere = matiereRepository.findById(id).orElse(null);
        return matiereMapper.toDTO(matiere);
    }

    @GetMapping("/classe/{classeId}")
    public List<MatiereDTO> getMatieresByClasse(@PathVariable Integer classeId) {
        return matiereRepository.findByClasseId(classeId).stream()
                .map(matiereMapper::toDTO)
                .collect(Collectors.toList());
    }

    @PostMapping
    public MatiereDTO createMatiere(@RequestBody Matiere matiereRequest) {
        Matiere matiere = new Matiere();
        matiere.setNomMatiere(matiereRequest.getNomMatiere());
        matiere.setNbreHeure(matiereRequest.getNbreHeure());
        matiere.setCoefficient(matiereRequest.getCoefficient());

        if (matiereRequest.getClasse() != null && matiereRequest.getClasse().getId() != null) {
            Classe classe = classeRepository.findById(matiereRequest.getClasse().getId()).orElse(null);
            matiere.setClasse(classe);
        }

        Matiere savedMatiere = matiereRepository.save(matiere);
        return matiereMapper.toDTO(savedMatiere);
    }

    @PutMapping("/{id}")
    public MatiereDTO updateMatiere(@PathVariable Integer id, @RequestBody Matiere matiereRequest) {
        Matiere matiere = matiereRepository.findById(id).orElse(new Matiere());
        matiere.setId(id);
        matiere.setNomMatiere(matiereRequest.getNomMatiere());
        matiere.setNbreHeure(matiereRequest.getNbreHeure());
        matiere.setCoefficient(matiereRequest.getCoefficient());

        if (matiereRequest.getClasse() != null && matiereRequest.getClasse().getId() != null) {
            Classe classe = classeRepository.findById(matiereRequest.getClasse().getId()).orElse(null);
            matiere.setClasse(classe);
        }

        Matiere updatedMatiere = matiereRepository.save(matiere);
        return matiereMapper.toDTO(updatedMatiere);
    }

    @DeleteMapping("/{id}")
    public void deleteMatiere(@PathVariable Integer id) {
        matiereRepository.deleteById(id);
    }
}