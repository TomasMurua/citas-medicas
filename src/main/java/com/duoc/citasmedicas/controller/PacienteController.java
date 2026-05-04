package com.duoc.citasmedicas.controller;

import com.duoc.citasmedicas.dto.PacienteRequestDto;
import com.duoc.citasmedicas.dto.PacienteResponseDto;
import com.duoc.citasmedicas.service.PacienteService;
import jakarta.validation.Valid;
import org.springframework.hateoas.CollectionModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@RestController
@RequestMapping("/pacientes")
public class PacienteController {

    private final PacienteService pacienteService;

    public PacienteController(PacienteService pacienteService) {
        this.pacienteService = pacienteService;
    }

    @GetMapping
    public CollectionModel<PacienteResponseDto> listar() {
        List<PacienteResponseDto> pacientes = pacienteService.getAll();
        pacientes.forEach(this::agregarLinks);
        return CollectionModel.of(pacientes,
                linkTo(methodOn(PacienteController.class).listar()).withSelfRel());
    }

    @GetMapping("/{id}")
    public PacienteResponseDto obtener(@PathVariable Long id) {
        return agregarLinks(pacienteService.getById(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PacienteResponseDto crear(@Valid @RequestBody PacienteRequestDto dto) {
        return agregarLinks(pacienteService.create(dto));
    }

    @PutMapping("/{id}")
    public PacienteResponseDto actualizar(@PathVariable Long id, @Valid @RequestBody PacienteRequestDto dto) {
        return agregarLinks(pacienteService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        pacienteService.delete(id);
        return ResponseEntity.noContent().build();
    }

    private PacienteResponseDto agregarLinks(PacienteResponseDto p) {
        p.add(linkTo(methodOn(PacienteController.class).obtener(p.getId())).withSelfRel());
        p.add(linkTo(methodOn(PacienteController.class).listar()).withRel("pacientes"));
        return p;
    }
}
