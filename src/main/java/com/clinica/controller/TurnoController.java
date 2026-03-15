package com.clinica.controller;

import com.clinica.entity.Turno;
import com.clinica.repository.TurnoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/turnos")
@CrossOrigin(origins = "*")
public class TurnoController {

    private final TurnoRepository repository;

    public TurnoController(TurnoRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Turno> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Turno> obtener(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Turno crear(@RequestBody Turno turno) {
        return repository.save(turno);
    }
}
