package com.sistema.citas_medicas.Controladores;

import com.sistema.citas_medicas.Objetos.Consulta;
import com.sistema.citas_medicas.Servicio.ConsultaServicio;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@RequestMapping("/api/consultas")
@RequiredArgsConstructor
public class ConsultaControlador {
    @Autowired
    private final ConsultaServicio consultaService;

    @PreAuthorize("hasAnyRole('ADMIN','PACIENTE')")
    @PostMapping
    public ResponseEntity<Consulta> guardar(
            @Valid @RequestBody Consulta consulta) {

        return ResponseEntity.ok(
                consultaService.guardar(consulta));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public ResponseEntity<List<Consulta>> listar() {

        return ResponseEntity.ok(
                consultaService.listar());
    }

    @PreAuthorize("hasAnyRole('ADMIN','MEDICO')")
    @GetMapping("/agenda")
    public ResponseEntity<List<Consulta>> agendaMedica() {

        return ResponseEntity.ok(
                consultaService.agendaMedica());
    }

    @PreAuthorize("hasRole('PACIENTE')")
    @GetMapping("/mis-consultas")
    public ResponseEntity<List<Consulta>> misConsultas() {

        return ResponseEntity.ok(
                consultaService.misConsultas());
    }

    @PreAuthorize("hasRole('MEDICO')")
    @PutMapping("/{id}/atender")
    public ResponseEntity<Consulta> atender(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                consultaService.atender(id));
    }

    @PreAuthorize("hasAnyRole('ADMIN','PACIENTE')")
    @PutMapping("/{id}/cancelar")
    public ResponseEntity<Consulta> cancelar(
            @PathVariable Long id) {
        return ResponseEntity.ok(
                consultaService.cancelar(id));
    }
}





