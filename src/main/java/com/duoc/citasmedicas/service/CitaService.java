package com.duoc.citasmedicas.service;

import com.duoc.citasmedicas.model.Cita;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CitaService {

    private List<Cita> citas = new ArrayList<>();

    public CitaService() {
        citas.add(new Cita(1L, 1L, 1L, "2026-04-02", "09:30", "Control de presión arterial", "programada"));
        citas.add(new Cita(2L, 2L, 2L, "2026-03-28", "11:00", "Revisión pediátrica hijo", "completada"));
        citas.add(new Cita(3L, 3L, 3L, "2026-04-05", "15:00", "Evaluación lunar sospechoso", "programada"));
        citas.add(new Cita(4L, 1L, 3L, "2026-03-25", "10:00", "Consulta dermatológica", "cancelada"));
    }

    public List<Cita> getAll() {
        return citas;
    }

    public Cita getById(Long id) {
        return citas.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public List<Cita> getByPacienteId(Long pacienteId) {
        return citas.stream()
                .filter(c -> c.getPacienteId().equals(pacienteId))
                .collect(Collectors.toList());
    }
}
