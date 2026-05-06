package com.mitocode.dto;

import java.time.LocalDateTime;
import java.util.List;

public class MatriculaDTO {
    private Long id;
    private LocalDateTime fechaMatricula;
    private boolean estado;
    private EstudianteDTO estudiante;
    private List<DetalleMatriculaDTO> detalleMatricula;
}

