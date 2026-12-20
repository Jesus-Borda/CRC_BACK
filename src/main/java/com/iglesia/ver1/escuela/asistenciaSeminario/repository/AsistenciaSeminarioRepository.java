package com.iglesia.ver1.escuela.asistenciaSeminario.repository;

import com.iglesia.ver1.escuela.asistenciaSeminario.model.AsistenciaSeminario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AsistenciaSeminarioRepository extends JpaRepository<AsistenciaSeminario, Long> {
    List<AsistenciaSeminario> findByEstudiante_Id(Long id);
}
