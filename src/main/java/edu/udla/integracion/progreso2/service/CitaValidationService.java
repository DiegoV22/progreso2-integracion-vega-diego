package edu.udla.integracion.progreso2.service;

import edu.udla.integracion.progreso2.model.CitaRequest;
import org.springframework.stereotype.Service;

@Service
public class CitaValidationService {

    public String validar(CitaRequest cita) {
        if (cita.getIdCita() == null || cita.getIdCita().isBlank()) return "idCita es obligatorio";
        if (cita.getPaciente() == null || cita.getPaciente().isBlank()) return "paciente es obligatorio";
        if (cita.getCorreo() == null || cita.getCorreo().isBlank()) return "correo es obligatorio";
        if (cita.getEspecialidad() == null || cita.getEspecialidad().isBlank()) return "especialidad es obligatoria";
        if (cita.getFechaCita() == null || cita.getFechaCita().isBlank()) return "fechaCita es obligatoria";
        if (cita.getSede() == null || cita.getSede().isBlank()) return "sede es obligatoria";
        if (cita.getValor() == null || cita.getValor() <= 0) return "valor debe ser mayor a 0";
        return null;
    }
}