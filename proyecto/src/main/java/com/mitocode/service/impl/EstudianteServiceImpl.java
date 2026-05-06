package com.mitocode.service.impl;

import com.mitocode.exception.ModelNotFoundException;
import com.mitocode.model.Estudiante;
import com.mitocode.repo.IEstudianteRepo;
import com.mitocode.service.IEstudianteService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EstudianteServiceImpl implements IEstudianteService {

    private final IEstudianteRepo repo;

    public EstudianteServiceImpl(IEstudianteRepo repo) {
        this.repo = repo;
    }

    @Override
    public Estudiante crear(Estudiante estudiante) {
        return repo.save(estudiante);
    }

    @Override
    public List<Estudiante> listar() {
        return repo.findAll();
    }

    @Override
    public Estudiante buscarPorId(Integer id) {
        return repo.findById(id)
                .orElseThrow(() -> new ModelNotFoundException("Estudiante no encontrado"));
    }

    @Override
    public void eliminar(Integer id) {
        repo.deleteById(id);
    }
    @Override
    public Estudiante actualizar(Integer id, Estudiante estudiante) {
        Estudiante existente = repo.findById(id)
                .orElseThrow(() -> new ModelNotFoundException("Estudiante no encontrado"));

        // Actualizamos los campos necesarios
        existente.setNombres(estudiante.getNombres());
        existente.setApellidos(estudiante.getApellidos());
        existente.setDni(estudiante.getDni());
        existente.setEdad(estudiante.getEdad());

        return repo.save(existente);
    }

}

