package com.duoc.citasmedicas.service;

import com.duoc.citasmedicas.dto.PacienteRequestDto;
import com.duoc.citasmedicas.exception.ResourceNotFoundException;
import com.duoc.citasmedicas.model.Paciente;
import com.duoc.citasmedicas.repository.PacienteRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PacienteService {

    private static final Logger log = LoggerFactory.getLogger(PacienteService.class);

    private final PacienteRepository repository;

    public PacienteService(PacienteRepository repository) {
        this.repository = repository;
    }

    public List<Paciente> getAll() {
        log.debug("Listando pacientes");
        return repository.findAll();
    }

    public Paciente getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Paciente no encontrado: id=" + id));
    }

    public Paciente create(PacienteRequestDto dto) {
        log.info("Creando paciente nombre={}", dto.getNombre());
        Paciente p = new Paciente(dto.getNombre(), dto.getEdad(), dto.getEmail());
        return repository.save(p);
    }

    public Paciente update(Long id, PacienteRequestDto dto) {
        Paciente existente = getById(id);
        existente.setNombre(dto.getNombre());
        existente.setEdad(dto.getEdad());
        existente.setEmail(dto.getEmail());
        log.info("Actualizando paciente id={}", id);
        return repository.save(existente);
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Paciente no encontrado: id=" + id);
        }
        log.info("Eliminando paciente id={}", id);
        repository.deleteById(id);
    }
}
