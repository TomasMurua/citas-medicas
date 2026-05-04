package com.duoc.citasmedicas.dto;

import org.springframework.hateoas.RepresentationModel;

public class PacienteResponseDto extends RepresentationModel<PacienteResponseDto> {

    private Long id;
    private String nombre;
    private int edad;
    private String email;

    public PacienteResponseDto() {}

    public PacienteResponseDto(Long id, String nombre, int edad, String email) {
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
        this.email = email;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}
