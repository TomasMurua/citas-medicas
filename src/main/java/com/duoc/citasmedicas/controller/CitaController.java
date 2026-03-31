package com.duoc.citasmedicas.controller;

import com.duoc.citasmedicas.model.Cita;
import com.duoc.citasmedicas.service.CitaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/citas")
public class CitaController {

    private final CitaService citaService;

    public CitaController(CitaService citaService) {
        this.citaService = citaService;
    }

    @GetMapping
    public List<Cita> listar() {
        return citaService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cita> obtener(@PathVariable Long id) {
        Cita cita = citaService.getById(id);
        if (cita == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(cita);
    }

    @GetMapping("/paciente/{id}")
    public List<Cita> porPaciente(@PathVariable Long id) {
        return citaService.getByPacienteId(id);
    }
}
