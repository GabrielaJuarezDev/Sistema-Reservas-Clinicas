package com.clinica.controller;

import com.clinica.entity.Profesional;
import com.clinica.repository.ProfesionalRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/profesionales")
@CrossOrigin(origins = "*")
public class ProfesionalController {

    private final ProfesionalRepository repository;

    public ProfesionalController(ProfesionalRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Profesional> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Profesional> obtener(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Profesional crear(@RequestBody Profesional profesional) {
        return repository.save(profesional);
    }
}
