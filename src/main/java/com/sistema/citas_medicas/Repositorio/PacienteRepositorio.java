package com.sistema.citas_medicas.Repositorio;

import com.sistema.citas_medicas.Objetos.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PacienteRepositorio extends JpaRepository<Paciente, Long> {

    boolean existsByEmail(String email);

}
