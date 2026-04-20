package com.duoc.citasmedicas.repository;

import com.duoc.citasmedicas.model.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}
