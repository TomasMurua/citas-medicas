package com.duoc.citasmedicas.controller;

import com.duoc.citasmedicas.model.Doctor;
import com.duoc.citasmedicas.service.DoctorService;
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
}
