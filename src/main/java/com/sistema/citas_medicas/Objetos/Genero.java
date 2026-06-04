package com.sistema.citas_medicas.Objetos;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "genero")
@Getter
@Setter
public class Genero {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El género es obligatorio")
    @Size(min = 3, max = 20, message = "El género debe tener entre 3 y 20 caracteres")
    @Column(nullable = false, unique = true)
    private String genero;
}