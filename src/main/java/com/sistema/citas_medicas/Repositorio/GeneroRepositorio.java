package com.sistema.citas_medicas.Repositorio;

import com.sistema.citas_medicas.Objetos.Genero;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface GeneroRepositorio extends JpaRepository<Genero, Long> {

    Optional<Genero> findByGenero(String genero);

    boolean existsByGenero(String genero);
}