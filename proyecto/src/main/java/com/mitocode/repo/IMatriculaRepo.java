package com.mitocode.repo;

import com.mitocode.model.Matricula;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IMatriculaRepo extends JpaRepository<Matricula, Long> {
    // Ejemplo: buscar matrículas por estudiante
    List<Matricula> findByEstudianteId(Integer estudianteId);
}

