package com.duoc.citasmedicas.config;

import com.duoc.citasmedicas.model.Cita;
import com.duoc.citasmedicas.model.Doctor;
import com.duoc.citasmedicas.model.Paciente;
import com.duoc.citasmedicas.repository.CitaRepository;
import com.duoc.citasmedicas.repository.DoctorRepository;
import com.duoc.citasmedicas.repository.PacienteRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class DataInitializer implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataInitializer.class);

    private final DoctorRepository doctorRepo;
    private final PacienteRepository pacienteRepo;
    private final CitaRepository citaRepo;

    public DataInitializer(DoctorRepository doctorRepo,
                           PacienteRepository pacienteRepo,
                           CitaRepository citaRepo) {
        this.doctorRepo = doctorRepo;
        this.pacienteRepo = pacienteRepo;
        this.citaRepo = citaRepo;
    }

    @Override
    public void run(String... args) {
        if (doctorRepo.count() > 0) {
            log.info("Base de datos ya tiene datos, se omite carga inicial");
            return;
        }
        log.info("Cargando datos iniciales...");

        Doctor d1 = doctorRepo.save(new Doctor("Dra. Andrea Vergara", "Cardiologia"));
        Doctor d2 = doctorRepo.save(new Doctor("Dr. Sebastian Morales", "Pediatria"));
        Doctor d3 = doctorRepo.save(new Doctor("Dra. Paula Fuentes", "Dermatologia"));

        Paciente p1 = pacienteRepo.save(new Paciente("Catalina Rojas", 28, "catalina.rojas@mail.com"));
        Paciente p2 = pacienteRepo.save(new Paciente("Felipe Munoz", 45, "felipe.munoz@mail.com"));
        Paciente p3 = pacienteRepo.save(new Paciente("Javiera Contreras", 33, "javiera.contreras@mail.com"));
        pacienteRepo.save(new Paciente("Diego Sepulveda", 61, "diego.sepulveda@mail.com"));

        citaRepo.save(new Cita(p1.getId(), d1.getId(), LocalDate.of(2026, 4, 2), "09:30",
                "Control de presion arterial", "programada"));
        citaRepo.save(new Cita(p2.getId(), d2.getId(), LocalDate.of(2026, 3, 28), "11:00",
                "Revision pediatrica hijo", "completada"));
        citaRepo.save(new Cita(p3.getId(), d3.getId(), LocalDate.of(2026, 4, 5), "15:00",
                "Evaluacion lunar sospechoso", "programada"));
        citaRepo.save(new Cita(p1.getId(), d3.getId(), LocalDate.of(2026, 3, 25), "10:00",
                "Consulta dermatologica", "cancelada"));

        log.info("Datos iniciales cargados: {} doctores, {} pacientes, {} citas",
                doctorRepo.count(), pacienteRepo.count(), citaRepo.count());
    }
}
