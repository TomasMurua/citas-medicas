package com.duoc.citasmedicas.service;

import com.duoc.citasmedicas.dto.CitaRequestDto;
import com.duoc.citasmedicas.dto.CitaResponseDto;
import com.duoc.citasmedicas.exception.ResourceNotFoundException;
import com.duoc.citasmedicas.model.Cita;
import com.duoc.citasmedicas.repository.CitaRepository;
import com.duoc.citasmedicas.repository.DoctorRepository;
import com.duoc.citasmedicas.repository.PacienteRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CitaService {

    private static final Logger log = LoggerFactory.getLogger(CitaService.class);

    private final CitaRepository citaRepository;
    private final DoctorRepository doctorRepository;
    private final PacienteRepository pacienteRepository;

    public CitaService(CitaRepository citaRepository,
                       DoctorRepository doctorRepository,
                       PacienteRepository pacienteRepository) {
        this.citaRepository = citaRepository;
        this.doctorRepository = doctorRepository;
        this.pacienteRepository = pacienteRepository;
    }

    public List<CitaResponseDto> getAll() {
        return citaRepository.findAll().stream().map(this::toDto).toList();
    }

    public CitaResponseDto getById(Long id) {
        Cita c = citaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cita no encontrada: id=" + id));
        return toDto(c);
    }

    public List<CitaResponseDto> getByPacienteId(Long pacienteId) {
        return citaRepository.findByPacienteId(pacienteId).stream().map(this::toDto).toList();
    }

    public List<CitaResponseDto> getByEstado(String estado) {
        return citaRepository.findByEstado(estado).stream().map(this::toDto).toList();
    }

    public CitaResponseDto create(CitaRequestDto dto) {
        validarReferencias(dto);
        Cita c = new Cita(dto.getPacienteId(), dto.getDoctorId(),
                dto.getFecha(), dto.getHora(), dto.getMotivo(), dto.getEstado());
        log.info("Creando cita paciente={} doctor={} fecha={}",
                dto.getPacienteId(), dto.getDoctorId(), dto.getFecha());
        return toDto(citaRepository.save(c));
    }

    public CitaResponseDto update(Long id, CitaRequestDto dto) {
        Cita existente = citaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cita no encontrada: id=" + id));
        validarReferencias(dto);
        existente.setPacienteId(dto.getPacienteId());
        existente.setDoctorId(dto.getDoctorId());
        existente.setFecha(dto.getFecha());
        existente.setHora(dto.getHora());
        existente.setMotivo(dto.getMotivo());
        existente.setEstado(dto.getEstado());
        log.info("Actualizando cita id={}", id);
        return toDto(citaRepository.save(existente));
    }

    public void delete(Long id) {
        if (!citaRepository.existsById(id)) {
            throw new ResourceNotFoundException("Cita no encontrada: id=" + id);
        }
        log.info("Eliminando cita id={}", id);
        citaRepository.deleteById(id);
    }

    private void validarReferencias(CitaRequestDto dto) {
        if (!pacienteRepository.existsById(dto.getPacienteId())) {
            throw new ResourceNotFoundException("Paciente no encontrado: id=" + dto.getPacienteId());
        }
        if (!doctorRepository.existsById(dto.getDoctorId())) {
            throw new ResourceNotFoundException("Doctor no encontrado: id=" + dto.getDoctorId());
        }
    }

    private CitaResponseDto toDto(Cita c) {
        return new CitaResponseDto(c.getId(), c.getPacienteId(), c.getDoctorId(),
                c.getFecha(), c.getHora(), c.getMotivo(), c.getEstado());
    }
}
