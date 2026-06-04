package com.sistema.citas_medicas.Repositorio;

import com.sistema.citas_medicas.Objetos.Especialidad;
import org.springframework.data.jpa.repository.JpaRepository;
public interface EspecialidadRepositorio 
    extends JpaRepository<Especialidad, Long>{
    boolean existsByNombre(String nombre);
}
