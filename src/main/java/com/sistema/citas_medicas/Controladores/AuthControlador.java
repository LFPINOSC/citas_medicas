package com.sistema.citas_medicas.Controladores;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import com.sistema.citas_medicas.DTO.LoginRequest;
import com.sistema.citas_medicas.Objetos.Medico;
import com.sistema.citas_medicas.Objetos.Paciente;
import com.sistema.citas_medicas.Objetos.Usuario;
import com.sistema.citas_medicas.Repositorio.MedicoRepositorio;
import com.sistema.citas_medicas.Repositorio.PacienteRepositorio;
import com.sistema.citas_medicas.Seguridad.JwtUtil;
import com.sistema.citas_medicas.Servicio.UsuarioServicio;
import com.sistema.citas_medicas.enums.Rol;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/login")
@RequiredArgsConstructor
public class AuthControlador {

    private final UsuarioServicio usuarioServicio;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;
    private final PacienteRepositorio pacienteRepositorio;
    private final MedicoRepositorio medicoRepositorio;

    @PostMapping
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {

        Usuario usuario = usuarioServicio
                .fyUsuarioUsername(request.getUsername())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Usuario no encontrado"
                ));

        if (!passwordEncoder.matches(request.getPassword(), usuario.getPassword())) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Credenciales inválidas"
            );
        }
        if (!usuario.isActivo()) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Debe activar su cuenta desde el correo"
            );
        }
        String token = jwtUtil.generarToken(usuario.getUsername());

        Long personaId = null;

        if (usuario.getRol() == Rol.PACIENTE) {
            personaId = pacienteRepositorio.findByUsuario(usuario)
                    .map(Paciente::getId)
                    .orElse(null);
        }

        if (usuario.getRol() == Rol.MEDICO) {
            personaId = medicoRepositorio.findByUsuario(usuario)
                    .map(Medico::getId)
                    .orElse(null);
        }

        Map<String, Object> respuesta = new HashMap<>();
        respuesta.put("token", token);
        respuesta.put("usuarioId", usuario.getId());
        respuesta.put("personaId", personaId);
        respuesta.put("username", usuario.getUsername());
        respuesta.put("rol", usuario.getRol().name());
        respuesta.put("activo", usuario.isActivo());

        return ResponseEntity.ok(respuesta);
    }
}