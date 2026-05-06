package com.mitocode.repo;

import com.mitocode.model.Estudiante;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IEstudianteRepo extends JpaRepository<Estudiante, Integer> {
    // Aquí puedes agregar consultas personalizadas si lo necesitas
}

