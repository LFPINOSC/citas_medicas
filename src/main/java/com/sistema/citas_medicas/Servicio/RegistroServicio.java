package com.sistema.citas_medicas.Servicio;


import com.sistema.citas_medicas.DTO.RegistroPacienteRequest;
import com.sistema.citas_medicas.Objetos.Genero;
import com.sistema.citas_medicas.Objetos.Paciente;
import com.sistema.citas_medicas.Objetos.Usuario;
import com.sistema.citas_medicas.Repositorio.GeneroRepositorio;
import com.sistema.citas_medicas.Repositorio.PacienteRepositorio;
import com.sistema.citas_medicas.Repositorio.UsuarioRepositorio;
import com.sistema.citas_medicas.enums.Rol;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RegistroServicio {

    private final UsuarioRepositorio usuarioRepositorio;
    private final PacienteRepositorio pacienteRepositorio;
    private final GeneroRepositorio generoRepositorio;
    private final PasswordEncoder passwordEncoder;
    private final CorreoServicio correoServicio;

    public String registrarPaciente(RegistroPacienteRequest request) {

        if (usuarioRepositorio.existsByUsername(request.getUsername())) {
            throw new RuntimeException("El usuario ya existe");
        }

        if (pacienteRepositorio.existsByEmail(request.getEmail())) {
            throw new RuntimeException("El correo ya está registrado");
        }

        Genero genero = generoRepositorio.findById(request.getGeneroId())
                .orElseThrow(() -> new RuntimeException("Género no encontrado"));

        String token = UUID.randomUUID().toString();

        Usuario usuario = new Usuario();
        usuario.setUsername(request.getUsername());
        usuario.setPassword(passwordEncoder.encode(request.getPassword()));
        usuario.setRol(Rol.PACIENTE);
        usuario.setActivo(false);
        usuario.setTokenVerificacion(token);

        usuarioRepositorio.save(usuario);

        Paciente paciente = new Paciente();
        paciente.setNombre(request.getNombre());
        paciente.setApellido(request.getApellido());
        paciente.setEmail(request.getEmail());
        paciente.setTelefono(request.getTelefono());
        paciente.setDireccion(request.getDireccion());
        paciente.setFechaNacimiento(request.getFechaNacimiento());
        paciente.setEdad(request.getEdad());
        paciente.setLatitud(request.getLatitud());
        paciente.setLongitud(request.getLongitud());
        paciente.setGenero(genero);
        paciente.setUsuario(usuario);

        pacienteRepositorio.save(paciente);

        correoServicio.enviarVerificacion(request.getEmail(), token);

        return "Registro correcto. Revise su correo para activar la cuenta.";
    }

    public String verificarCuenta(String token) {

        Usuario usuario = usuarioRepositorio.findByTokenVerificacion(token)
                .orElseThrow(() -> new RuntimeException("Token inválido"));

        usuario.setActivo(true);
        usuario.setTokenVerificacion(null);

        usuarioRepositorio.save(usuario);

        return "Cuenta activada correctamente";
    }
}