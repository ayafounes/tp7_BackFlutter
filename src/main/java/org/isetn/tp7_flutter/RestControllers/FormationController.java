package org.isetn.tp7_flutter.RestControllers;

import org.isetn.tp7_flutter.dto.FormationDTO;
import org.isetn.tp7_flutter.entities.Formation;
import org.isetn.tp7_flutter.mapper.FormationMapper;
import org.isetn.tp7_flutter.repository.FormationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/formations")
public class FormationController {

    @Autowired
    private FormationRepository formationRepository;

    @Autowired
    private FormationMapper formationMapper;

    @GetMapping
    public List<FormationDTO> getAllFormations() {
        return formationRepository.findAll().stream()
                .map(formationMapper::toDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public FormationDTO getFormationById(@PathVariable Integer id) {
        Formation formation = formationRepository.findById(id).orElse(null);
        return formationMapper.toDTO(formation);
    }

    @PostMapping
    public FormationDTO createFormation(@RequestBody FormationDTO formationDTO) {
        Formation formation = formationMapper.toEntity(formationDTO);
        Formation savedFormation = formationRepository.save(formation);
        return formationMapper.toDTO(savedFormation);
    }

    @PutMapping("/{id}")
    public FormationDTO updateFormation(@PathVariable Integer id, @RequestBody FormationDTO formationDTO) {
        formationDTO.setId(id);
        Formation formation = formationMapper.toEntity(formationDTO);
        Formation updatedFormation = formationRepository.save(formation);
        return formationMapper.toDTO(updatedFormation);
    }

    @DeleteMapping("/{id}")
    public void deleteFormation(@PathVariable Integer id) {
        formationRepository.deleteById(id);
    }
}