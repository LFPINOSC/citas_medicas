package com.sistema.citas_medicas.DTO;



import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegistroPacienteRequest {

    private String username;
    private String password;

    private String nombre;
    private String apellido;
    private String email;
    private String telefono;
    private String direccion;
    private LocalDate fechaNacimiento;
    private int edad;

    private Double latitud;
    private Double longitud;

    private Long generoId;
}