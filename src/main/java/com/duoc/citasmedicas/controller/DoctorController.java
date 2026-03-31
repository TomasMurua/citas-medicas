package com.duoc.citasmedicas.controller;

import com.duoc.citasmedicas.model.Doctor;
import com.duoc.citasmedicas.service.DoctorService;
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
    public ResponseEntity<Doctor> obtener(@PathVariable Long id) {
        Doctor doctor = doctorService.getById(id);
        if (doctor == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(doctor);
    }
}
