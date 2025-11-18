package org.isetn.tp7_flutter.RestControllers;

import org.isetn.tp7_flutter.dto.ClasseDTO;
import org.isetn.tp7_flutter.entities.Classe;
import org.isetn.tp7_flutter.mapper.ClasseMapper;
import org.isetn.tp7_flutter.repository.ClasseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/classes")
public class ClasseController {

    @Autowired
    private ClasseRepository classeRepository;

    @Autowired
    private ClasseMapper classeMapper;

    @GetMapping
    public List<ClasseDTO> getAllClasses() {
        return classeRepository.findAll().stream()
                .map(classeMapper::toDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ClasseDTO getClasseById(@PathVariable Integer id) {
        Classe classe = classeRepository.findById(id).orElse(null);
        return classeMapper.toDTO(classe);
    }

    @PostMapping
    public ClasseDTO createClasse(@RequestBody ClasseDTO classeDTO) {
        Classe classe = classeMapper.toEntity(classeDTO);
        Classe savedClasse = classeRepository.save(classe);
        return classeMapper.toDTO(savedClasse);
    }

    @PutMapping("/{id}")
    public ClasseDTO updateClasse(@PathVariable Integer id, @RequestBody ClasseDTO classeDTO) {
        classeDTO.setId(id);
        Classe classe = classeMapper.toEntity(classeDTO);
        Classe updatedClasse = classeRepository.save(classe);
        return classeMapper.toDTO(updatedClasse);
    }

    @DeleteMapping("/{id}")
    public void deleteClasse(@PathVariable Integer id) {
        classeRepository.deleteById(id);
    }
}