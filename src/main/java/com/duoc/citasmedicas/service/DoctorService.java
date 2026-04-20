package com.duoc.citasmedicas.service;

import com.duoc.citasmedicas.dto.DoctorRequestDto;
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

    public List<Doctor> getAll() {
        log.debug("Listando todos los doctores");
        return repository.findAll();
    }

    public Doctor getById(Long id) {
        log.debug("Buscando doctor id={}", id);
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor no encontrado: id=" + id));
    }

    public Doctor create(DoctorRequestDto dto) {
        log.info("Creando doctor nombre={}", dto.getNombre());
        Doctor d = new Doctor(dto.getNombre(), dto.getEspecialidad());
        return repository.save(d);
    }

    public Doctor update(Long id, DoctorRequestDto dto) {
        Doctor existente = getById(id);
        existente.setNombre(dto.getNombre());
        existente.setEspecialidad(dto.getEspecialidad());
        log.info("Actualizando doctor id={}", id);
        return repository.save(existente);
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Doctor no encontrado: id=" + id);
        }
        log.info("Eliminando doctor id={}", id);
        repository.deleteById(id);
    }
}
