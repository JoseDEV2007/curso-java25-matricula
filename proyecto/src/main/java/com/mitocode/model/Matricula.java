package com.mitocode.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data                   // Genera automáticamente getters, setters, toString, equals y hashCode
@NoArgsConstructor      // Constructor vacío (necesario para JPA)
@AllArgsConstructor     // Constructor con todos los campos
public class Matricula {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime fechaMatricula;
    private boolean estado;

    @ManyToOne
    private Estudiante estudiante;

    @OneToMany(mappedBy = "matricula", cascade = CascadeType.ALL)
    private List<DetalleMatricula> detalleMatricula;
}
