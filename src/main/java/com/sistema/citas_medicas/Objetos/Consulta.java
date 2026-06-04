package com.sistema.citas_medicas.Objetos;


import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;


@Entity
@Table(name="consultas")
@Getter
@Setter
public class Consulta {



    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;



    @NotBlank(message="El número de consulta es obligatorio")
    @Column(unique=true, nullable=false)
    private String numeroConsulta;




    @NotNull(message="La fecha es obligatoria")
    private LocalDate fecha;



    @NotNull(message="La hora es obligatoria")
    private LocalTime hora;




    private String motivo;



    private Double costo;



    private Integer estado;
    
    // 1=Reservada
    // 2=Atendida
    // 3=Cancelada







    // Relación con paciente

    @ManyToOne
    @JoinColumn(
        name="paciente_id",
        nullable=false
    )
    private Paciente paciente;







    // Relación con medico

    @ManyToOne
    @JoinColumn(
        name="medico_id",
        nullable=false
    )
    private Medico medico;







    // Relación con consultorio

    @ManyToOne
    @JoinColumn(
        name="consultorio_id",
        nullable=false
    )
    private Consultorio consultorio;



}
