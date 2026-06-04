package com.sistema.citas_medicas.Servicio;


import com.sistema.citas_medicas.Objetos.Consultorio;
import com.sistema.citas_medicas.Repositorio.ConsultorioRepositorio;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;



@Service
public class ConsultorioServicio {



    @Autowired
    private ConsultorioRepositorio consultorioRepositorio;





    public List<Consultorio> listar(){

        return consultorioRepositorio.findAll();

    }







    public Consultorio buscar(Long id){


        return consultorioRepositorio.findById(id)
                .orElseThrow(
                    () -> new RuntimeException(
                        "Consultorio no encontrado"
                    )
                );

    }








    public Consultorio guardar(
            Consultorio consultorio){



        if(consultorioRepositorio.existsByNumeroConsultorio(
                consultorio.getNumeroConsultorio())){


            throw new RuntimeException(
                "El número de consultorio ya existe"
            );

        }



        return consultorioRepositorio.save(consultorio);


    }









    public Consultorio actualizar(
            Long id,
            Consultorio consultorio){



        Consultorio actual = buscar(id);



        actual.setNumeroConsultorio(
                consultorio.getNumeroConsultorio()
        );


        actual.setUbicacion(
                consultorio.getUbicacion()
        );


        actual.setPiso(
                consultorio.getPiso()
        );


        actual.setArea(
                consultorio.getArea()
        );


        actual.setActivo(
                consultorio.isActivo()
        );



        return consultorioRepositorio.save(actual);

    }









    public void eliminar(Long id){


        Consultorio consultorio = buscar(id);


        consultorioRepositorio.delete(consultorio);


    }


}