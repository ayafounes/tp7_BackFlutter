package org.isetn.tp7_flutter.RestControllers;

import org.isetn.tp7_flutter.dto.EtudiantDTO;
import org.isetn.tp7_flutter.entities.Etudiant;
import org.isetn.tp7_flutter.entities.Classe;
import org.isetn.tp7_flutter.entities.Formation;
import org.isetn.tp7_flutter.mapper.EtudiantMapper;
import org.isetn.tp7_flutter.repository.EtudiantRepository;
import org.isetn.tp7_flutter.repository.ClasseRepository;
import org.isetn.tp7_flutter.repository.FormationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/etudiants")
public class EtudiantController {

    @Autowired
    private EtudiantRepository etudiantRepository;

    @Autowired
    private ClasseRepository classeRepository;

    @Autowired
    private FormationRepository formationRepository;

    @Autowired
    private EtudiantMapper etudiantMapper;

    @GetMapping
    public List<EtudiantDTO> getAllEtudiants() {
        return etudiantRepository.findAll().stream()
                .map(etudiantMapper::toDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public EtudiantDTO getEtudiantById(@PathVariable Integer id) {
        Etudiant etudiant = etudiantRepository.findById(id).orElse(null);
        return etudiantMapper.toDTO(etudiant);
    }

    @GetMapping("/classe/{classeId}")
    public List<EtudiantDTO> getEtudiantsByClasse(@PathVariable Integer classeId) {
        return etudiantRepository.findByClasseId(classeId).stream()
                .map(etudiantMapper::toDTO)
                .collect(Collectors.toList());
    }

    @PostMapping
    public EtudiantDTO createEtudiant(@RequestBody Etudiant etudiantRequest) {
        Etudiant etudiant = new Etudiant();
        etudiant.setNom(etudiantRequest.getNom());
        etudiant.setPrenom(etudiantRequest.getPrenom());
        etudiant.setDateNais(etudiantRequest.getDateNais());

        if (etudiantRequest.getClasse() != null && etudiantRequest.getClasse().getId() != null) {
            Classe classe = classeRepository.findById(etudiantRequest.getClasse().getId()).orElse(null);
            etudiant.setClasse(classe);
        }

        if (etudiantRequest.getFormation() != null && etudiantRequest.getFormation().getId() != null) {
            Formation formation = formationRepository.findById(etudiantRequest.getFormation().getId()).orElse(null);
            etudiant.setFormation(formation);
        }

        Etudiant savedEtudiant = etudiantRepository.save(etudiant);
        return etudiantMapper.toDTO(savedEtudiant);
    }

    @PutMapping("/{id}")
    public EtudiantDTO updateEtudiant(@PathVariable Integer id, @RequestBody Etudiant etudiantRequest) {
        Etudiant etudiant = etudiantRepository.findById(id).orElse(new Etudiant());
        etudiant.setId(id);
        etudiant.setNom(etudiantRequest.getNom());
        etudiant.setPrenom(etudiantRequest.getPrenom());
        etudiant.setDateNais(etudiantRequest.getDateNais());

        if (etudiantRequest.getClasse() != null && etudiantRequest.getClasse().getId() != null) {
            Classe classe = classeRepository.findById(etudiantRequest.getClasse().getId()).orElse(null);
            etudiant.setClasse(classe);
        }

        if (etudiantRequest.getFormation() != null && etudiantRequest.getFormation().getId() != null) {
            Formation formation = formationRepository.findById(etudiantRequest.getFormation().getId()).orElse(null);
            etudiant.setFormation(formation);
        }

        Etudiant updatedEtudiant = etudiantRepository.save(etudiant);
        return etudiantMapper.toDTO(updatedEtudiant);
    }

    @DeleteMapping("/{id}")
    public void deleteEtudiant(@PathVariable Integer id) {
        etudiantRepository.deleteById(id);
    }
}