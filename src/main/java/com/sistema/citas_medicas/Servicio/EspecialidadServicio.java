package com.sistema.citas_medicas.Servicio;

import com.sistema.citas_medicas.Objetos.Especialidad;
import com.sistema.citas_medicas.Repositorio.EspecialidadRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EspecialidadServicio {
    @Autowired
    private EspecialidadRepositorio repositorio;
    public List<Especialidad> listar(){

        return repositorio.findAll();

    }

    public Especialidad buscar(Long id){


        return repositorio.findById(id)
                .orElseThrow(
                    () -> new RuntimeException(
                        "Especialidad no encontrada"
                    )
                );

    }
    public Especialidad guardar(
            Especialidad especialidad){


        if(repositorio.existsByNombre(
                especialidad.getNombre())){


            throw new RuntimeException(
                "La especialidad ya existe"
            );

        }


        return repositorio.save(especialidad);

    }
    public Especialidad actualizar(
            Long id,
            Especialidad especialidad){


        Especialidad actual = buscar(id);


        actual.setNombre(
            especialidad.getNombre()
        );


        return repositorio.save(actual);

    }

    public void eliminar(Long id){


        Especialidad e = buscar(id);


        repositorio.delete(e);

    }
}