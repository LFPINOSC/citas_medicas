package com.sistema.citas_medicas.Configuracion;

import com.sistema.citas_medicas.Objetos.Usuario;
import com.sistema.citas_medicas.Repositorio.UsuarioRepositorio;
import com.sistema.citas_medicas.enums.Rol;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Configuration
public class DataInicial {

    @Bean
    CommandLineRunner crearUsuariosIniciales(
            UsuarioRepositorio usuarioRepositorio) {

        return args -> {

            BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

            // ADMIN
            if (usuarioRepositorio.findByUsername("admin").isEmpty()) {
                Usuario admin = new Usuario();
                admin.setUsername("admin");
                admin.setPassword(encoder.encode("admin123"));
                admin.setRol(Rol.ADMIN);
                admin.setActivo(true);

                usuarioRepositorio.save(admin);
            }

            // MEDICO
            if (usuarioRepositorio.findByUsername("medico").isEmpty()) {
                Usuario medico = new Usuario();
                medico.setUsername("medico");
                medico.setPassword(encoder.encode("medico123"));
                medico.setRol(Rol.MEDICO);
                medico.setActivo(true);

                usuarioRepositorio.save(medico);
            }

            // PACIENTE
            if (usuarioRepositorio.findByUsername("paciente").isEmpty()) {
                Usuario paciente = new Usuario();
                paciente.setUsername("paciente");
                paciente.setPassword(encoder.encode("paciente123"));
                paciente.setRol(Rol.PACIENTE);
                paciente.setActivo(true);

                usuarioRepositorio.save(paciente);
            }

            System.out.println("Usuarios iniciales creados.");
        };
    }
}