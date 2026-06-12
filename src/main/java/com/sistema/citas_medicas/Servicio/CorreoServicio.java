package com.sistema.citas_medicas.Servicio;

import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CorreoServicio {

    private final JavaMailSender mailSender;

    public void enviarVerificacion(String destino, String token) {

        String enlace = "http://localhost:8080/api/auth/verificar?token=" + token;

        SimpleMailMessage mensaje = new SimpleMailMessage();
        mensaje.setTo(destino);
        mensaje.setSubject("Activación de cuenta");
        mensaje.setText(
                "Bienvenido al Sistema de Citas Médicas.\n\n" +
                "Para activar tu cuenta ingresa al siguiente enlace:\n" +
                enlace
        );

        mailSender.send(mensaje);
    }
}