package com.sistema.citas_medicas.Repositorio;


import com.sistema.citas_medicas.Objetos.Medico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface MedicoRepositorio 
        extends JpaRepository<Medico, Long> {
    boolean existsByEmail(String email);
    boolean existsByLicenciaProfesional(String licenciaProfesional);
    
}