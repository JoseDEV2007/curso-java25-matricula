package com.mitocode.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data                   // Genera automáticamente getters, setters, toString, equals y hashCode
@NoArgsConstructor      // Genera constructor vacío
@AllArgsConstructor     // Genera constructor con todos los parámetros
@Table(name = "curso")
public class Curso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    /*@Column(name = "id_curso") // importante: coincide con la FK*/
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    @Pattern(regexp = "^[A-Za-zÁÉÍÓÚáéíóúÑñ\\s]+$",
            message = "El nombre debe contener solo letras")
    private String nombre;

    @NotBlank(message = "Las siglas son obligatorias")
    @Pattern(regexp = "^[A-Za-z]+$", message = "Las siglas deben contener solo letras")
    private String siglas;

    @NotNull(message = "El estado es obligatorio")
    private Boolean estado;
}
