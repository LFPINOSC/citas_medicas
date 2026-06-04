package com.sistema.citas_medicas.Controladores;
import com.sistema.citas_medicas.Objetos.Paciente;
import com.sistema.citas_medicas.Servicio.PacienteServicio;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/pacientes")
@CrossOrigin("*")
@RequiredArgsConstructor
public class PacienteControlador {

    private final PacienteServicio pacienteServicio;

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<Paciente>> listar() {
        return ResponseEntity.ok(
                pacienteServicio.listar()
        );
    }
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','PACIENTE')")
    public ResponseEntity<Paciente> buscar(
            @PathVariable Long id) {
        return ResponseEntity.ok(
                pacienteServicio.buscar(id)
        );
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','PACIENTE')")
    public ResponseEntity<?> guardar(
            @Valid @RequestBody Paciente paciente) {
        try {

            return ResponseEntity.ok(
                    pacienteServicio.guardar(paciente)
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','PACIENTE')")
    public ResponseEntity<?> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody Paciente paciente) {
        try {

            return ResponseEntity.ok(
                    pacienteServicio.actualizar(
                            id,
                            paciente
                    )
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> eliminar(
            @PathVariable Long id) {

        try {

            pacienteServicio.eliminar(id);

            return ResponseEntity.ok(
                    "Paciente eliminado correctamente"
            );

        } catch (Exception e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
}