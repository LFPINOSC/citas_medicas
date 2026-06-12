package com.sistema.citas_medicas.Objetos;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="consultorios")
@Getter
@Setter
public class Consultorio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El número del consultorio es obligatorio")
    @Column(nullable = false, unique = true)
    private String numeroConsultorio;

    @NotBlank(message = "La ubicación es obligatoria")
    private String ubicacion;

    @NotBlank(message = "El piso es obligatorio")
    private String piso;

    @NotNull(message = "El área es obligatoria")
    @Positive(message = "El área debe ser mayor a cero")
    private Double area;

    // Coordenadas para mostrar en el mapa
    @NotNull(message = "La latitud es obligatoria")
    @DecimalMin(value = "-90.0", message = "La latitud mínima es -90")
    @DecimalMax(value = "90.0", message = "La latitud máxima es 90")
    @Column(nullable = false)
    private Double latitud;

    @NotNull(message = "La longitud es obligatoria")
    @DecimalMin(value = "-180.0", message = "La longitud mínima es -180")
    @DecimalMax(value = "180.0", message = "La longitud máxima es 180")
    @Column(nullable = false)
    private Double longitud;

    private boolean activo = true;
}