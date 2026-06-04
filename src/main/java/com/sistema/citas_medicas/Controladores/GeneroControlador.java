package com.sistema.citas_medicas.Controladores;


import com.sistema.citas_medicas.Objetos.Genero;
import com.sistema.citas_medicas.Servicio.GeneroServicio;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;


import java.util.List;


@RestController
@RequestMapping("/api/generos")
@CrossOrigin("*")
@PreAuthorize("hasRole('ADMIN')")
public class GeneroControlador {

    @Autowired
    private final GeneroServicio servicio;
    public GeneroControlador(GeneroServicio servicio) {
        this.servicio = servicio;
    }
    @GetMapping
    public List<Genero> listar(){
        return servicio.listar();
    }
    @GetMapping("/{id}")
    public ResponseEntity<Genero> buscar(
            @PathVariable Long id){

        return ResponseEntity.ok(
                servicio.buscar(id)
        );
    }
    @PostMapping
    public ResponseEntity<?> guardar(
            @Valid @RequestBody Genero genero){


        return ResponseEntity.ok(
                servicio.guardar(genero)
        );
    }
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody Genero genero){
        return ResponseEntity.ok(
                servicio.actualizar(id,genero)
        );
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(
            @PathVariable Long id){
        servicio.eliminar(id);
        return ResponseEntity.ok(
                "Género eliminado"
        );
    }
}