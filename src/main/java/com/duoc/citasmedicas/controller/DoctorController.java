package com.duoc.citasmedicas.controller;

import com.duoc.citasmedicas.dto.DoctorRequestDto;
import com.duoc.citasmedicas.dto.DoctorResponseDto;
import com.duoc.citasmedicas.service.DoctorService;
import jakarta.validation.Valid;
import org.springframework.hateoas.CollectionModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@RestController
@RequestMapping("/doctores")
public class DoctorController {

    private final DoctorService doctorService;

    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    @GetMapping
    public CollectionModel<DoctorResponseDto> listar() {
        List<DoctorResponseDto> doctores = doctorService.getAll();
        doctores.forEach(this::agregarLinks);
        return CollectionModel.of(doctores,
                linkTo(methodOn(DoctorController.class).listar()).withSelfRel());
    }

    @GetMapping("/{id}")
    public DoctorResponseDto obtener(@PathVariable Long id) {
        return agregarLinks(doctorService.getById(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public DoctorResponseDto crear(@Valid @RequestBody DoctorRequestDto dto) {
        return agregarLinks(doctorService.create(dto));
    }

    @PutMapping("/{id}")
    public DoctorResponseDto actualizar(@PathVariable Long id, @Valid @RequestBody DoctorRequestDto dto) {
        return agregarLinks(doctorService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        doctorService.delete(id);
        return ResponseEntity.noContent().build();
    }

    private DoctorResponseDto agregarLinks(DoctorResponseDto d) {
        d.add(linkTo(methodOn(DoctorController.class).obtener(d.getId())).withSelfRel());
        d.add(linkTo(methodOn(DoctorController.class).listar()).withRel("doctores"));
        return d;
    }
}
