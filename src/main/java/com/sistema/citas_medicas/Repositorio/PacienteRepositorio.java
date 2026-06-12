package com.sistema.citas_medicas.Repositorio;

import com.sistema.citas_medicas.Objetos.Paciente;
import com.sistema.citas_medicas.Objetos.Usuario;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface PacienteRepositorio extends JpaRepository<Paciente, Long> {
    
    boolean existsByEmail(String email);
    Optional<Paciente> findByUsuario(Usuario usuario);
}
