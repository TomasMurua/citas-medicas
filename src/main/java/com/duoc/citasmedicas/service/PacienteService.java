package com.duoc.citasmedicas.service;

import com.duoc.citasmedicas.dto.PacienteRequestDto;
import com.duoc.citasmedicas.dto.PacienteResponseDto;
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

    public List<PacienteResponseDto> getAll() {
        log.debug("Listando pacientes");
        return repository.findAll().stream().map(this::toDto).toList();
    }

    public PacienteResponseDto getById(Long id) {
        Paciente p = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Paciente no encontrado: id=" + id));
        return toDto(p);
    }

    public PacienteResponseDto create(PacienteRequestDto dto) {
        log.info("Creando paciente nombre={}", dto.getNombre());
        Paciente p = new Paciente(dto.getNombre(), dto.getEdad(), dto.getEmail());
        return toDto(repository.save(p));
    }

    public PacienteResponseDto update(Long id, PacienteRequestDto dto) {
        Paciente existente = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Paciente no encontrado: id=" + id));
        existente.setNombre(dto.getNombre());
        existente.setEdad(dto.getEdad());
        existente.setEmail(dto.getEmail());
        log.info("Actualizando paciente id={}", id);
        return toDto(repository.save(existente));
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Paciente no encontrado: id=" + id);
        }
        log.info("Eliminando paciente id={}", id);
        repository.deleteById(id);
    }

    private PacienteResponseDto toDto(Paciente p) {
        return new PacienteResponseDto(p.getId(), p.getNombre(), p.getEdad(), p.getEmail());
    }
}
