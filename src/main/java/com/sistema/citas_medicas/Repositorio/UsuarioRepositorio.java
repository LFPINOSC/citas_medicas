package com.sistema.citas_medicas.Repositorio;


import com.sistema.citas_medicas.Objetos.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.Optional;


public interface UsuarioRepositorio 
        extends JpaRepository<Usuario,Long>{


    Optional<Usuario> findByUsername(String username);


}
