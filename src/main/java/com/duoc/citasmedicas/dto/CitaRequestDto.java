package com.duoc.citasmedicas.dto;

import jakarta.validation.constraints.*;

import java.time.LocalDate;

public class CitaRequestDto {

    @NotNull(message = "pacienteId es obligatorio")
    private Long pacienteId;

    @NotNull(message = "doctorId es obligatorio")
    private Long doctorId;

    @NotNull(message = "La fecha es obligatoria")
    private LocalDate fecha;

    @NotBlank(message = "La hora es obligatoria")
    @Pattern(regexp = "^([01]\\d|2[0-3]):[0-5]\\d$", message = "Hora formato HH:mm (24h)")
    private String hora;

    @Size(max = 200, message = "El motivo no puede exceder 200 caracteres")
    private String motivo;

    @NotBlank(message = "El estado es obligatorio")
    @Pattern(regexp = "programada|completada|cancelada",
             message = "Estado debe ser: programada, completada o cancelada")
    private String estado;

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
