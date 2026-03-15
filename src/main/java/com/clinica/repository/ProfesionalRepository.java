package com.clinica.repository;

import com.clinica.entity.Profesional;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProfesionalRepository extends JpaRepository<Profesional, Long> {
    List<Profesional> findByEspecialidad(String especialidad);
}
