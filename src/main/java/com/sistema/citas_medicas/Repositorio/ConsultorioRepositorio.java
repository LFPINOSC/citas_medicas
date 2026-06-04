package com.sistema.citas_medicas.Repositorio;


import com.sistema.citas_medicas.Objetos.Consultorio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface ConsultorioRepositorio 
        extends JpaRepository<Consultorio, Long> {


    boolean existsByNumeroConsultorio(String numeroConsultorio);


}
