package com.duoc.citasmedicas.service;

import com.duoc.citasmedicas.model.Paciente;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PacienteService {

    private List<Paciente> pacientes = new ArrayList<>();

    public PacienteService() {
        pacientes.add(new Paciente(1L, "Catalina Rojas", 28, "catalina.rojas@mail.com"));
        pacientes.add(new Paciente(2L, "Felipe Muñoz", 45, "felipe.munoz@mail.com"));
        pacientes.add(new Paciente(3L, "Javiera Contreras", 33, "javiera.contreras@mail.com"));
        pacientes.add(new Paciente(4L, "Diego Sepúlveda", 61, "diego.sepulveda@mail.com"));
    }

    public List<Paciente> getAll() {
        return pacientes;
    }

    public Paciente getById(Long id) {
        return pacientes.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}
