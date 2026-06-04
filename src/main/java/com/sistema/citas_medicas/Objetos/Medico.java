package com.sistema.citas_medicas.Objetos;


import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;


@Entity
@Table(name = "medicos")
@Getter
@Setter
public class Medico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 2, max = 100,
          message = "El nombre debe tener entre 2 y 100 caracteres")
    @Column(nullable = false)
    private String nombre;

    @NotBlank(message = "El apellido es obligatorio")
    @Size(min = 2, max = 100,
          message = "El apellido debe tener entre 2 y 100 caracteres")
    @Column(nullable = false)
    private String apellido;

    @NotBlank(message = "El correo es obligatorio")
    @Email(message = "Correo inválido")
    @Column(unique = true)
    private String email;

    @NotBlank(message = "El teléfono es obligatorio")
    @Pattern(
        regexp = "^[0-9]{7,15}$",
        message = "Teléfono inválido"
    )
    private String telefono;

    @NotBlank(message = "El número de licencia es obligatorio")
    @Column(unique = true)
    private String licenciaProfesional;

    @ManyToOne
    @JoinColumn(
        name = "especialidad_id",
        nullable = false
    )
    private Especialidad especialidad;

    private boolean activo = true;

}