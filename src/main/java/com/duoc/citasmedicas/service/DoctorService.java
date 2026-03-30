package com.duoc.citasmedicas.service;

import com.duoc.citasmedicas.model.Doctor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DoctorService {

    private List<Doctor> doctores = new ArrayList<>();

    public DoctorService() {
        doctores.add(new Doctor(1L, "Dra. Andrea Vergara", "Cardiología"));
        doctores.add(new Doctor(2L, "Dr. Sebastián Morales", "Pediatría"));
        doctores.add(new Doctor(3L, "Dra. Paula Fuentes", "Dermatología"));
    }

    public List<Doctor> getAll() {
        return doctores;
    }

    public Doctor getById(Long id) {
        return doctores.stream()
                .filter(d -> d.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}
