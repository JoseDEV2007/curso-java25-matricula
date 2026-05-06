package com.mitocode.controller;

import com.mitocode.model.Matricula;
import com.mitocode.service.IMatriculaService;   // ← CORRECTO
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/matriculas")
public class MatriculaController {

    private final IMatriculaService matriculaService;

    public MatriculaController(IMatriculaService matriculaService) {
        this.matriculaService = matriculaService;
    }

    @PostMapping
    public ResponseEntity<Matricula> registrar(@Valid @RequestBody Matricula matricula) {
        return ResponseEntity.ok(matriculaService.registrar(matricula));
    }

    @GetMapping("/cursos-estudiantes")
    public ResponseEntity<Map<String, List<String>>> cursosConEstudiantes() {
        return ResponseEntity.ok(matriculaService.obtenerCursosConEstudiantes());
    }
}
