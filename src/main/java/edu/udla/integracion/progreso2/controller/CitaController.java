package edu.udla.integracion.progreso2.controller;

import edu.udla.integracion.progreso2.model.CitaRequest;
import edu.udla.integracion.progreso2.service.CitaValidationService;
import org.apache.camel.ProducerTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Map;

@RestController
@RequestMapping("/api/citas")
public class CitaController {

    private final CitaValidationService validationService;
    private final ProducerTemplate producerTemplate;

    public CitaController(CitaValidationService validationService, ProducerTemplate producerTemplate) {
        this.validationService = validationService;
        this.producerTemplate = producerTemplate;
    }

    @PostMapping
    public ResponseEntity<?> registrarCita(@RequestBody CitaRequest cita) {
        String error = validationService.validar(cita);

        if (error != null) {
            producerTemplate.sendBody("direct:citaInvalida", cita.getIdCita() + " | " + error + " | " + LocalDateTime.now());
            return ResponseEntity.badRequest().body(Map.of(
                    "estado", "ERROR",
                    "mensaje", error
            ));
        }

        producerTemplate.sendBody("direct:procesarCita", cita);

        return ResponseEntity.ok(Map.of(
                "estado", "OK",
                "mensaje", "Cita registrada e integración iniciada",
                "idCita", cita.getIdCita()
        ));
    }
}