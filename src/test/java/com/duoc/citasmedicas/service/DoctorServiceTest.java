package com.duoc.citasmedicas.service;

import com.duoc.citasmedicas.dto.DoctorRequestDto;
import com.duoc.citasmedicas.dto.DoctorResponseDto;
import com.duoc.citasmedicas.exception.ResourceNotFoundException;
import com.duoc.citasmedicas.model.Doctor;
import com.duoc.citasmedicas.repository.DoctorRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DoctorServiceTest {

    @Mock
    private DoctorRepository doctorRepository;

    @InjectMocks
    private DoctorService doctorService;

    private Doctor doctorMuestra;

    @BeforeEach
    void setUp() {
        doctorMuestra = new Doctor("Dra. Lopez", "Cardiologia");
        doctorMuestra.setId(1L);
    }

    @Test
    void getById_devuelveDtoMapeadoCuandoExiste() {
        when(doctorRepository.findById(1L)).thenReturn(Optional.of(doctorMuestra));

        DoctorResponseDto dto = doctorService.getById(1L);

        assertThat(dto.getId()).isEqualTo(1L);
        assertThat(dto.getNombre()).isEqualTo("Dra. Lopez");
        assertThat(dto.getEspecialidad()).isEqualTo("Cardiologia");
    }

    @Test
    void getById_lanzaResourceNotFoundCuandoNoExiste() {
        when(doctorRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> doctorService.getById(99L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("99");
    }

    @Test
    void create_persisteYDevuelveDto() {
        DoctorRequestDto req = new DoctorRequestDto();
        req.setNombre("Dr. Soto");
        req.setEspecialidad("Pediatria");
        Doctor guardado = new Doctor("Dr. Soto", "Pediatria");
        guardado.setId(5L);
        when(doctorRepository.save(any(Doctor.class))).thenReturn(guardado);

        DoctorResponseDto dto = doctorService.create(req);

        assertThat(dto.getId()).isEqualTo(5L);
        assertThat(dto.getNombre()).isEqualTo("Dr. Soto");
    }

    @Test
    void getAll_mapeaListaCompleta() {
        Doctor otro = new Doctor("Dr. Perez", "Traumatologia");
        otro.setId(2L);
        when(doctorRepository.findAll()).thenReturn(List.of(doctorMuestra, otro));

        List<DoctorResponseDto> dtos = doctorService.getAll();

        assertThat(dtos).hasSize(2);
        assertThat(dtos.get(1).getEspecialidad()).isEqualTo("Traumatologia");
    }
}
