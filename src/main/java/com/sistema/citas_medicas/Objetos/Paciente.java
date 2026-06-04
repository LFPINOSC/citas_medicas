package com.sistema.citas_medicas.Objetos;

import java.time.LocalDate;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "pacientes")
@Getter
@Setter
public class Paciente {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 3, max = 50,
          message = "El nombre debe tener entre 3 y 50 caracteres")
    @Column(nullable = false)
    private String nombre;



    @NotBlank(message = "El apellido es obligatorio")
    @Size(min = 3, max = 50,
          message = "El apellido debe tener entre 3 y 50 caracteres")
    private String apellido;



    @NotBlank(message = "El correo es obligatorio")
    @Email(message = "Correo electrónico inválido")
    @Column(unique = true)
    private String email;



    @Pattern(
        regexp="^[0-9]{10}$",
        message="El teléfono debe tener 10 números"
    )
    private String telefono;



    @Size(max = 150,
          message="La dirección no puede superar 150 caracteres")
    private String direccion;



    @NotBlank(message = "La fecha de nacimiento es obligatoria")
    private LocalDate fechaNacimiento;



    @Min(value = 0, message="La edad no puede ser negativa")
    @Max(value = 120, message="Edad no válida")
    private int edad;



    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(
        name="genero_id",
        nullable=false
    )
    private Genero genero;

}