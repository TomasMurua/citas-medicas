package com.duoc.citasmedicas.controller;

import com.duoc.citasmedicas.dto.DoctorRequestDto;
import com.duoc.citasmedicas.model.Doctor;
import com.duoc.citasmedicas.service.DoctorService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/doctores")
public class DoctorController {

    private final DoctorService doctorService;

    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    @GetMapping
    public List<Doctor> listar() {
        return doctorService.getAll();
    }

    @GetMapping("/{id}")
    public Doctor obtener(@PathVariable Long id) {
        return doctorService.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Doctor crear(@Valid @RequestBody DoctorRequestDto dto) {
        return doctorService.create(dto);
    }

    @PutMapping("/{id}")
    public Doctor actualizar(@PathVariable Long id, @Valid @RequestBody DoctorRequestDto dto) {
        return doctorService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        doctorService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
