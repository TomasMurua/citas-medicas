package com.duoc.citasmedicas.controller;

import com.duoc.citasmedicas.dto.CitaRequestDto;
import com.duoc.citasmedicas.dto.CitaResponseDto;
import com.duoc.citasmedicas.service.CitaService;
import jakarta.validation.Valid;
import org.springframework.hateoas.CollectionModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@RestController
@RequestMapping("/citas")
public class CitaController {

    private final CitaService citaService;

    public CitaController(CitaService citaService) {
        this.citaService = citaService;
    }

    @GetMapping
    public CollectionModel<CitaResponseDto> listar() {
        List<CitaResponseDto> citas = citaService.getAll();
        citas.forEach(this::agregarLinks);
        return CollectionModel.of(citas,
                linkTo(methodOn(CitaController.class).listar()).withSelfRel());
    }

    @GetMapping("/{id}")
    public CitaResponseDto obtener(@PathVariable Long id) {
        return agregarLinks(citaService.getById(id));
    }

    @GetMapping("/paciente/{id}")
    public CollectionModel<CitaResponseDto> porPaciente(@PathVariable Long id) {
        List<CitaResponseDto> citas = citaService.getByPacienteId(id);
        citas.forEach(this::agregarLinks);
        return CollectionModel.of(citas,
                linkTo(methodOn(CitaController.class).porPaciente(id)).withSelfRel(),
                linkTo(methodOn(CitaController.class).listar()).withRel("citas"));
    }

    @GetMapping("/estado/{estado}")
    public CollectionModel<CitaResponseDto> porEstado(@PathVariable String estado) {
        List<CitaResponseDto> citas = citaService.getByEstado(estado);
        citas.forEach(this::agregarLinks);
        return CollectionModel.of(citas,
                linkTo(methodOn(CitaController.class).porEstado(estado)).withSelfRel(),
                linkTo(methodOn(CitaController.class).listar()).withRel("citas"));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CitaResponseDto crear(@Valid @RequestBody CitaRequestDto dto) {
        return agregarLinks(citaService.create(dto));
    }

    @PutMapping("/{id}")
    public CitaResponseDto actualizar(@PathVariable Long id, @Valid @RequestBody CitaRequestDto dto) {
        return agregarLinks(citaService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        citaService.delete(id);
        return ResponseEntity.noContent().build();
    }

    private CitaResponseDto agregarLinks(CitaResponseDto c) {
        c.add(linkTo(methodOn(CitaController.class).obtener(c.getId())).withSelfRel());
        c.add(linkTo(methodOn(CitaController.class).listar()).withRel("citas"));
        c.add(linkTo(methodOn(PacienteController.class).obtener(c.getPacienteId())).withRel("paciente"));
        c.add(linkTo(methodOn(DoctorController.class).obtener(c.getDoctorId())).withRel("doctor"));
        return c;
    }
}
