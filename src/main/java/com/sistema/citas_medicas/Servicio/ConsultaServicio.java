package com.sistema.citas_medicas.Servicio;

import com.sistema.citas_medicas.Objetos.Consulta;
import com.sistema.citas_medicas.Repositorio.ConsultaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ConsultaServicio {

    private final ConsultaRepositorio consultaRepositorio;

    public ConsultaServicio(
            ConsultaRepositorio consultaRepositorio) {
        this.consultaRepositorio = consultaRepositorio;
    }

    public List<Consulta> listar() {
        return consultaRepositorio.findAll();
    }

    public Consulta buscar(Long id) {
        return consultaRepositorio.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Consulta no encontrada"));
    }

    public Consulta guardar(Consulta consulta) {

        if (consultaRepositorio.existsByNumeroConsulta(
                consulta.getNumeroConsulta())) {

            throw new RuntimeException(
                    "El número de consulta ya existe");
        }

        return consultaRepositorio.save(consulta);
    }

    public Consulta actualizar(
            Long id,
            Consulta consulta) {

        Consulta actual = buscar(id);

        actual.setFecha(consulta.getFecha());
        actual.setHora(consulta.getHora());
        actual.setMotivo(consulta.getMotivo());
        actual.setCosto(consulta.getCosto());
        actual.setEstado(consulta.getEstado());
        actual.setPaciente(consulta.getPaciente());
        actual.setMedico(consulta.getMedico());
        actual.setConsultorio(consulta.getConsultorio());

        return consultaRepositorio.save(actual);
    }

    public void eliminar(Long id) {
        consultaRepositorio.delete(buscar(id));
    }
    public List<Consulta> agendaMedica() {
        return consultaRepositorio.findAll();
    }
    public List<Consulta> misConsultas() {
        return consultaRepositorio.findAll();
    } 

    public Consulta atender(Long id) {
        Consulta consulta = buscar(id);
        consulta.setEstado(2); // Atendida
        return consultaRepositorio.save(consulta);
    }
    public Consulta cancelar(Long id) {
        Consulta consulta = buscar(id);
        consulta.setEstado(3); // Cancelada
        return consultaRepositorio.save(consulta);
    }
}