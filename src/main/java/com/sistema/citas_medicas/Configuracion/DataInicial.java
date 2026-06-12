package com.sistema.citas_medicas.Configuracion;

import java.time.LocalDate;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.sistema.citas_medicas.Objetos.Especialidad;
import com.sistema.citas_medicas.Objetos.Genero;
import com.sistema.citas_medicas.Objetos.Medico;
import com.sistema.citas_medicas.Objetos.Paciente;
import com.sistema.citas_medicas.Objetos.Usuario;
import com.sistema.citas_medicas.Repositorio.EspecialidadRepositorio;
import com.sistema.citas_medicas.Repositorio.GeneroRepositorio;
import com.sistema.citas_medicas.Repositorio.MedicoRepositorio;
import com.sistema.citas_medicas.Repositorio.PacienteRepositorio;
import com.sistema.citas_medicas.Repositorio.UsuarioRepositorio;
import com.sistema.citas_medicas.enums.Rol;

@Configuration
public class DataInicial {

    @Bean
    CommandLineRunner crearUsuariosIniciales(
            UsuarioRepositorio usuarioRepositorio,
            MedicoRepositorio medicoRepositorio,
            PacienteRepositorio pacienteRepositorio,
            EspecialidadRepositorio especialidadRepositorio,
            GeneroRepositorio generoRepositorio) {

        return args -> {

            BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

            Especialidad especialidad = especialidadRepositorio.findAll()
                    .stream()
                    .findFirst()
                    .orElseGet(() -> {
                        Especialidad e = new Especialidad();
                        e.setNombre("Medicina General");
                        return especialidadRepositorio.save(e);
                    });

            Genero genero = generoRepositorio.findAll()
                    .stream()
                    .findFirst()
                    .orElseGet(() -> {
                        Genero g = new Genero();
                        g.setGenero("Masculino");
                        return generoRepositorio.save(g);
                    });

            if (usuarioRepositorio.findByUsername("admin").isEmpty()) {
                Usuario admin = new Usuario();
                admin.setUsername("admin");
                admin.setPassword(encoder.encode("admin123"));
                admin.setRol(Rol.ADMIN);
                admin.setActivo(true);
                usuarioRepositorio.save(admin);
            }

            if (usuarioRepositorio.findByUsername("medico").isEmpty()) {

                Usuario usuarioMedico = new Usuario();
                usuarioMedico.setUsername("medico");
                usuarioMedico.setPassword(encoder.encode("medico123"));
                usuarioMedico.setRol(Rol.MEDICO);
                usuarioMedico.setActivo(true);
                usuarioMedico = usuarioRepositorio.save(usuarioMedico);

                Medico medico = new Medico();
                medico.setNombre("Juan");
                medico.setApellido("Pérez");
                medico.setEmail("medico@gmail.com");
                medico.setTelefono("0999999999");
                medico.setLicenciaProfesional("MED-001");
                medico.setEspecialidad(especialidad);
                medico.setActivo(true);
                medico.setUsuario(usuarioMedico);

                medicoRepositorio.save(medico);
            }

            if (usuarioRepositorio.findByUsername("paciente").isEmpty()) {

                Usuario usuarioPaciente = new Usuario();
                usuarioPaciente.setUsername("paciente");
                usuarioPaciente.setPassword(encoder.encode("paciente123"));
                usuarioPaciente.setRol(Rol.PACIENTE);
                usuarioPaciente.setActivo(true);
                usuarioPaciente = usuarioRepositorio.save(usuarioPaciente);

                Paciente paciente = new Paciente();
                paciente.setNombre("Luis");
                paciente.setApellido("Pinos");
                paciente.setEmail("paciente@gmail.com");
                paciente.setTelefono("0988888888");
                paciente.setDireccion("Cuenca");
                paciente.setFechaNacimiento(LocalDate.of(1998, 1, 15));
                paciente.setEdad(28);
                paciente.setLatitud(-2.90055);
                paciente.setLongitud(-79.00453);
                paciente.setGenero(genero);
                paciente.setUsuario(usuarioPaciente);

                pacienteRepositorio.save(paciente);
            }

            System.out.println("Datos iniciales creados correctamente.");
        };
    }
}