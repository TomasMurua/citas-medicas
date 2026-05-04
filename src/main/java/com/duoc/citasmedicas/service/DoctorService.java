package com.duoc.citasmedicas.service;

import com.duoc.citasmedicas.dto.DoctorRequestDto;
import com.duoc.citasmedicas.dto.DoctorResponseDto;
import com.duoc.citasmedicas.exception.ResourceNotFoundException;
import com.duoc.citasmedicas.model.Doctor;
import com.duoc.citasmedicas.repository.DoctorRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorService {

    private static final Logger log = LoggerFactory.getLogger(DoctorService.class);

    private final DoctorRepository repository;

    public DoctorService(DoctorRepository repository) {
        this.repository = repository;
    }

    public List<DoctorResponseDto> getAll() {
        log.debug("Listando todos los doctores");
        return repository.findAll().stream().map(this::toDto).toList();
    }

    public DoctorResponseDto getById(Long id) {
        log.debug("Buscando doctor id={}", id);
        Doctor d = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor no encontrado: id=" + id));
        return toDto(d);
    }

    public DoctorResponseDto create(DoctorRequestDto dto) {
        log.info("Creando doctor nombre={}", dto.getNombre());
        Doctor d = new Doctor(dto.getNombre(), dto.getEspecialidad());
        return toDto(repository.save(d));
    }

    public DoctorResponseDto update(Long id, DoctorRequestDto dto) {
        Doctor existente = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor no encontrado: id=" + id));
        existente.setNombre(dto.getNombre());
        existente.setEspecialidad(dto.getEspecialidad());
        log.info("Actualizando doctor id={}", id);
        return toDto(repository.save(existente));
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Doctor no encontrado: id=" + id);
        }
        log.info("Eliminando doctor id={}", id);
        repository.deleteById(id);
    }

    private DoctorResponseDto toDto(Doctor d) {
        return new DoctorResponseDto(d.getId(), d.getNombre(), d.getEspecialidad());
    }
}
