package com.sistema.citas_medicas.Repositorio;

import com.sistema.citas_medicas.Objetos.Usuario;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepositorio extends JpaRepository<Usuario, Long> {

    Optional<Usuario> findByUsername(String username);

    boolean existsByUsername(String username);

    Optional<Usuario> findByTokenVerificacion(String tokenVerificacion);
}