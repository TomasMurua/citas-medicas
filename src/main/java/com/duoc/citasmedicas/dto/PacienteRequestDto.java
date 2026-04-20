package com.duoc.citasmedicas.dto;

import jakarta.validation.constraints.*;

public class PacienteRequestDto {

    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 3, max = 100)
    private String nombre;

    @Min(value = 0, message = "La edad no puede ser negativa")
    @Max(value = 120, message = "Edad fuera de rango")
    private int edad;

    @NotBlank(message = "El email es obligatorio")
    @Email(message = "Email con formato invalido")
    @Size(max = 120)
    private String email;

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}
