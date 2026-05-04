package com.duoc.citasmedicas.dto;

import org.springframework.hateoas.RepresentationModel;

public class DoctorResponseDto extends RepresentationModel<DoctorResponseDto> {

    private Long id;
    private String nombre;
    private String especialidad;

    public DoctorResponseDto() {}

    public DoctorResponseDto(Long id, String nombre, String especialidad) {
        this.id = id;
        this.nombre = nombre;
        this.especialidad = especialidad;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }
}
