package com.duoc.citasmedicas.repository;

import com.duoc.citasmedicas.model.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PacienteRepository extends JpaRepository<Paciente, Long> {
}
