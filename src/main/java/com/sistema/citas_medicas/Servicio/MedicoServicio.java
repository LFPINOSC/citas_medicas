package com.sistema.citas_medicas.Servicio;

import com.sistema.citas_medicas.Objetos.Medico;
import com.sistema.citas_medicas.Repositorio.MedicoRepositorio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MedicoServicio {
    @Autowired
    private MedicoRepositorio medicoRepositorio;

    public List<Medico> listar(){

        return medicoRepositorio.findAll();

    }

    public Medico buscar(Long id){


        return medicoRepositorio.findById(id)
                .orElseThrow(
                    () -> new RuntimeException(
                        "Médico no encontrado"
                    )
                );

    }

    public Medico guardar(Medico medico){



        if(medicoRepositorio.existsByEmail(
                medico.getEmail())){


            throw new RuntimeException(
                "El correo del médico ya existe"
            );

        }


        if(medicoRepositorio.existsByLicenciaProfesional(
                medico.getLicenciaProfesional())){


            throw new RuntimeException(
                "La licencia profesional ya existe"
            );

        }

        return medicoRepositorio.save(medico);

    }
    public Medico actualizar(
            Long id,
            Medico medico){
        Medico actual = buscar(id);
        actual.setNombre(
                medico.getNombre()
        );
        actual.setApellido(
                medico.getApellido()
        );
        actual.setEmail(
                medico.getEmail()
        );
        actual.setTelefono(
                medico.getTelefono()
        );
        actual.setLicenciaProfesional(
                medico.getLicenciaProfesional()
        );
        actual.setEspecialidad(
                medico.getEspecialidad()
        );
        actual.setActivo(
                medico.isActivo()
        );
        return medicoRepositorio.save(actual);

    }
    public void eliminar(Long id){


        Medico medico = buscar(id);


        medicoRepositorio.delete(medico);


    }


}