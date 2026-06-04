package com.sistema.citas_medicas.Controladores;


import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.sistema.citas_medicas.DTO.LoginRequest;
import com.sistema.citas_medicas.Objetos.Usuario;
import com.sistema.citas_medicas.Seguridad.JwtUtil;
import com.sistema.citas_medicas.Servicio.UsuarioServicio;


import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/login")
@RequiredArgsConstructor

public class AuthControlador {
    @Autowired
    private final UsuarioServicio usuarioServicio;
    @Autowired
    private final JwtUtil jwtUtil;
    @Autowired
    private final PasswordEncoder passwordEncoder;
    
    @PostMapping
    public ResponseEntity<?> login(
            @RequestBody LoginRequest request) {

        System.out.println(
            "🔐 Intento de login: "
            + request.getUsername()
        );

        Usuario usuario = usuarioServicio
                .fyUsuarioUsername(
                        request.getUsername()
                )
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Usuario no encontrado"
                        )
                );

        if (!passwordEncoder.matches(
                request.getPassword(),
                usuario.getPassword())) {

            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Credenciales inválidas"
            );
        }

        String token = jwtUtil.generarToken(
                usuario.getUsername()
        );

        return ResponseEntity.ok(
                Map.of(
                        "token", token,
                        "username", usuario.getUsername(),
                        "rol", usuario.getRol().name(),
                        "activo", usuario.isActivo()
                )
        );
    }
}