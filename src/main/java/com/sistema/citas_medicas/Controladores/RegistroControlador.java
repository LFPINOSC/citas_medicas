package com.sistema.citas_medicas.Controladores;


import com.sistema.citas_medicas.DTO.RegistroPacienteRequest;
import com.sistema.citas_medicas.Servicio.RegistroServicio;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")
@RequiredArgsConstructor
public class RegistroControlador {

    private final RegistroServicio registroServicio;

    @PostMapping("/registro-paciente")
    public ResponseEntity<?> registrarPaciente(
            @RequestBody RegistroPacienteRequest request) {
        try {
            return ResponseEntity.ok(
                    registroServicio.registrarPaciente(request)
            );
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/verificar")
    public ResponseEntity<?> verificarCuenta(@RequestParam String token) {
        try {
            return ResponseEntity.ok(
                    registroServicio.verificarCuenta(token)
            );
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
