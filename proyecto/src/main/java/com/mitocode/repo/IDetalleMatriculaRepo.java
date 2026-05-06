package com.mitocode.repo;

import com.mitocode.model.DetalleMatricula;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IDetalleMatriculaRepo extends JpaRepository<DetalleMatricula, Long> {
    // Ejemplo: buscar detalles por curso
    List<DetalleMatricula> findByCursoId(Integer idCurso);
}

