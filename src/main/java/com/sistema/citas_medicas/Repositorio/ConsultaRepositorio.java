package com.sistema.citas_medicas.Repositorio;


import com.sistema.citas_medicas.Objetos.Consulta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface ConsultaRepositorio 
        extends JpaRepository<Consulta, Long> {


    boolean existsByNumeroConsulta(String numeroConsulta);


}
