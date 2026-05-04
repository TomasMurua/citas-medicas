package com.duoc.citasmedicas.controller;

import com.duoc.citasmedicas.dto.DoctorResponseDto;
import com.duoc.citasmedicas.service.DoctorService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.hateoas.CollectionModel;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DoctorControllerHateoasTest {

    @Mock
    private DoctorService doctorService;

    @InjectMocks
    private DoctorController doctorController;

    @Test
    void obtener_incluyeLinksHateoasSelfYDoctores() {
        DoctorResponseDto fuente = new DoctorResponseDto(1L, "Dra. Lopez", "Cardiologia");
        when(doctorService.getById(1L)).thenReturn(fuente);

        DoctorResponseDto resultado = doctorController.obtener(1L);

        assertThat(resultado.getLink("self")).isPresent();
        assertThat(resultado.getLink("doctores")).isPresent();
        assertThat(resultado.getRequiredLink("self").getHref()).contains("/doctores/1");
    }

    @Test
    void listar_devuelveCollectionConLinkSelf() {
        DoctorResponseDto fuente = new DoctorResponseDto(1L, "Dra. Lopez", "Cardiologia");
        when(doctorService.getAll()).thenReturn(List.of(fuente));

        CollectionModel<DoctorResponseDto> coleccion = doctorController.listar();

        assertThat(coleccion.getContent()).hasSize(1);
        assertThat(coleccion.getLink("self")).isPresent();
        DoctorResponseDto item = coleccion.getContent().iterator().next();
        assertThat(item.getLink("self")).isPresent();
    }
}
