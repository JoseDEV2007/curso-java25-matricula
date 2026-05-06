package com.mitocode.service.impl;

import com.mitocode.model.DetalleMatricula;
import com.mitocode.model.Matricula;
import com.mitocode.repo.IMatriculaRepo;
import com.mitocode.service.IMatriculaService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class MatriculaServiceImpl implements IMatriculaService {

    private final IMatriculaRepo matriculaRepo;

    public MatriculaServiceImpl(IMatriculaRepo matriculaRepo) {
        this.matriculaRepo = matriculaRepo;
    }

    @Override
    public Matricula registrar(Matricula matricula) {
        // Relación inversa: cada detalle debe apuntar a la matrícula
        if (matricula.getDetalleMatricula() != null) {
            for (DetalleMatricula detalle : matricula.getDetalleMatricula()) {
                detalle.setMatricula(matricula);
            }
        }
        return matriculaRepo.save(matricula);
    }

    @Override
    public Map<String, List<String>> obtenerCursosConEstudiantes() {
        return matriculaRepo.findAll().stream()
                .flatMap(m -> m.getDetalleMatricula().stream()
                        .map(det -> Map.entry(
                                det.getCurso().getNombre(),      // nombre del curso
                                m.getEstudiante().getNombres()   // nombre del estudiante
                        ))
                )
                .collect(Collectors.groupingBy(
                        Map.Entry::getKey,
                        Collectors.mapping(Map.Entry::getValue, Collectors.toList())
                ));
    }
}

