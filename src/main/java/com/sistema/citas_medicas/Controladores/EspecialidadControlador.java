package com.sistema.citas_medicas.Controladores;

import com.sistema.citas_medicas.Objetos.Especialidad;
import com.sistema.citas_medicas.Servicio.EspecialidadServicio;
import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@RequestMapping("/api/especialidades")
@CrossOrigin("*")
@PreAuthorize("hasRole('ADMIN')")
public class EspecialidadControlador {

    @Autowired
    private EspecialidadServicio servicio;

    @GetMapping
    public List<Especialidad> listar(){

        return servicio.listar();

    }

    @GetMapping("/{id}")
    public Especialidad buscar(
            @PathVariable Long id){

        return servicio.buscar(id);

    }

    @PostMapping
    public ResponseEntity<?> guardar(
            @Valid @RequestBody Especialidad e){


        return ResponseEntity.ok(
            servicio.guardar(e)
        );

    }
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(
            @PathVariable Long id,
            @RequestBody Especialidad e){


        return ResponseEntity.ok(
            servicio.actualizar(id,e)
        );

    }
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(
            @PathVariable Long id){


        servicio.eliminar(id);


        return ResponseEntity.ok(
            "Especialidad eliminada"
        );

    }

}
