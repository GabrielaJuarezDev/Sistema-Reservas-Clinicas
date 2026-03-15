package com.clinica.repository;

import com.clinica.entity.Turno;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.List;

public interface TurnoRepository extends JpaRepository<Turno, Long> {
    List<Turno> findByPacienteId(Long pacienteId);
    List<Turno> findByProfesionalId(Long profesionalId);
    List<Turno> findByFechaHoraBetween(LocalDateTime inicio, LocalDateTime fin);
}
