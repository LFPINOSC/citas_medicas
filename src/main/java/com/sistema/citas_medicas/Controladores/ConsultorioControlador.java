package com.sistema.citas_medicas.Controladores;
import com.sistema.citas_medicas.Objetos.Consultorio;
import com.sistema.citas_medicas.Servicio.ConsultorioServicio;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/consultorios")
@CrossOrigin("*")
@PreAuthorize("hasRole('ADMIN')")
public class ConsultorioControlador {
    @Autowired
    private ConsultorioServicio consultorioServicio;

    @GetMapping
    public ResponseEntity<List<Consultorio>> listar(){
        return ResponseEntity.ok(
            consultorioServicio.listar()
        );

    }
    @GetMapping("/{id}")
    public ResponseEntity<Consultorio> buscar(
            @PathVariable Long id){
        return ResponseEntity.ok(
            consultorioServicio.buscar(id)
        );
    }
    @PostMapping
    public ResponseEntity<?> guardar(
            @Valid @RequestBody Consultorio consultorio){
        try{


            return ResponseEntity.ok(
                consultorioServicio.guardar(
                    consultorio
                )
            );
        }catch(Exception e){
            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody Consultorio consultorio){
        try{
            return ResponseEntity.ok(
                consultorioServicio.actualizar(
                    id,
                    consultorio
                )
            );
        }catch(Exception e){
            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(
            @PathVariable Long id){
        try{
            consultorioServicio.eliminar(id);
            return ResponseEntity.ok(
                "Consultorio eliminado correctamente"
            );
        }catch(Exception e){
            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
}
