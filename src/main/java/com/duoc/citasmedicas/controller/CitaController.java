package com.duoc.citasmedicas.controller;

import com.duoc.citasmedicas.dto.CitaRequestDto;
import com.duoc.citasmedicas.model.Cita;
import com.duoc.citasmedicas.service.CitaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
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
    public Cita obtener(@PathVariable Long id) {
        return citaService.getById(id);
    }

    @GetMapping("/paciente/{id}")
    public List<Cita> porPaciente(@PathVariable Long id) {
        return citaService.getByPacienteId(id);
    }

    @GetMapping("/estado/{estado}")
    public List<Cita> porEstado(@PathVariable String estado) {
        return citaService.getByEstado(estado);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Cita crear(@Valid @RequestBody CitaRequestDto dto) {
        return citaService.create(dto);
    }

    @PutMapping("/{id}")
    public Cita actualizar(@PathVariable Long id, @Valid @RequestBody CitaRequestDto dto) {
        return citaService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        citaService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
