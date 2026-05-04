package com.duoc.citasmedicas.dto;

import org.springframework.hateoas.RepresentationModel;

import java.time.LocalDate;

public class CitaResponseDto extends RepresentationModel<CitaResponseDto> {

    private Long id;
    private Long pacienteId;
    private Long doctorId;
    private LocalDate fecha;
    private String hora;
    private String motivo;
    private String estado;

    public CitaResponseDto() {}

    public CitaResponseDto(Long id, Long pacienteId, Long doctorId, LocalDate fecha,
                           String hora, String motivo, String estado) {
        this.id = id;
        this.pacienteId = pacienteId;
        this.doctorId = doctorId;
        this.fecha = fecha;
        this.hora = hora;
        this.motivo = motivo;
        this.estado = estado;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getPacienteId() { return pacienteId; }
    public void setPacienteId(Long pacienteId) { this.pacienteId = pacienteId; }

    public Long getDoctorId() { return doctorId; }
    public void setDoctorId(Long doctorId) { this.doctorId = doctorId; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    public String getHora() { return hora; }
    public void setHora(String hora) { this.hora = hora; }

    public String getMotivo() { return motivo; }
    public void setMotivo(String motivo) { this.motivo = motivo; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
