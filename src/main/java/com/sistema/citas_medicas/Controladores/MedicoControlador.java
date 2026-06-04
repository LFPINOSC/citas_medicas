package com.sistema.citas_medicas.Controladores;




import com.sistema.citas_medicas.Objetos.Medico;
import com.sistema.citas_medicas.Servicio.MedicoServicio;


import jakarta.validation.Valid;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;


import java.util.List;




@RestController
@RequestMapping("/api/medicos")
@CrossOrigin("*")
@PreAuthorize("hasRole('ADMIN')")
public class MedicoControlador {



    @Autowired
    private MedicoServicio medicoServicio;







    // LISTAR
    @GetMapping
    public ResponseEntity<List<Medico>> listar(){


        return ResponseEntity.ok(
                medicoServicio.listar()
        );

    }








    // BUSCAR
    @GetMapping("/{id}")
    public ResponseEntity<Medico> buscar(
            @PathVariable Long id){


        return ResponseEntity.ok(
                medicoServicio.buscar(id)
        );

    }








    // GUARDAR
    @PostMapping
    public ResponseEntity<?> guardar(
            @Valid @RequestBody Medico medico){


        try{


            return ResponseEntity.ok(
                medicoServicio.guardar(medico)
            );



        }catch(Exception e){


            return ResponseEntity.badRequest()
                    .body(e.getMessage());

        }

    }








    // ACTUALIZAR
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody Medico medico){



        try{


            return ResponseEntity.ok(
                medicoServicio.actualizar(
                    id,
                    medico
                )
            );


        }catch(Exception e){


            return ResponseEntity.badRequest()
                    .body(e.getMessage());

        }


    }










    // ELIMINAR
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(
            @PathVariable Long id){



        try{


            medicoServicio.eliminar(id);



            return ResponseEntity.ok(
                "Médico eliminado correctamente"
            );



        }catch(Exception e){


            return ResponseEntity.badRequest()
                    .body(e.getMessage());

        }


    }



}