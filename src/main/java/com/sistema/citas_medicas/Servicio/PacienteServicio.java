package com.sistema.citas_medicas.Servicio;


import com.sistema.citas_medicas.Objetos.Paciente;
import com.sistema.citas_medicas.Repositorio.PacienteRepositorio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;



@Service
public class PacienteServicio {



    @Autowired
    private PacienteRepositorio pacienteRepositorio;





    public List<Paciente> listar(){

        return pacienteRepositorio.findAll();

    }







    public Paciente buscar(Long id){


        return pacienteRepositorio.findById(id)
                .orElseThrow(
                    () -> new RuntimeException(
                        "Paciente no encontrado"
                    )
                );

    }







    public Paciente guardar(Paciente paciente){



        if(pacienteRepositorio.existsByEmail(
                paciente.getEmail())){


            throw new RuntimeException(
                "El correo ya está registrado"
            );

        }



        return pacienteRepositorio.save(paciente);

    }







    public Paciente actualizar(
            Long id,
            Paciente paciente){



        Paciente actual = buscar(id);



        actual.setNombre(
                paciente.getNombre()
        );


        actual.setApellido(
                paciente.getApellido()
        );


        actual.setEmail(
                paciente.getEmail()
        );


        actual.setTelefono(
                paciente.getTelefono()
        );


        actual.setDireccion(
                paciente.getDireccion()
        );


        actual.setFechaNacimiento(
                paciente.getFechaNacimiento()
        );


        actual.setEdad(
                paciente.getEdad()
        );


        actual.setGenero(
                paciente.getGenero()
        );

        actual.setLatitud(paciente.getLatitud());
        actual.setLongitud(paciente.getLongitud());

        return pacienteRepositorio.save(actual);


    }







    public void eliminar(Long id){


        Paciente paciente = buscar(id);


        pacienteRepositorio.delete(paciente);


    }



}
