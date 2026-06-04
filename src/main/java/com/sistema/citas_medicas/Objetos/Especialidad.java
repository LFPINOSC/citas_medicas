package com.sistema.citas_medicas.Objetos;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
@Entity
@Table(name="especialidades")
@Getter
@Setter
public class Especialidad {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "La especialidad es obligatoria")
    @Size(min = 3, max = 100,
          message = "Debe tener entre 3 y 100 caracteres")
    @Column(nullable = false, unique = true)
    private String nombre;
}
