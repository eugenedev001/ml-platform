package com.labml.mlplatform.controller;

import com.labml.mlplatform.dto.ExperimentationDTO;
import com.labml.mlplatform.service.ExperimentationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/experimentations")
@RequiredArgsConstructor
@Tag(name = "Experimentations", description = "Gestion des expérimentations (dataset + modèle + métriques)")
public class ExperimentationController {

    private final ExperimentationService experimentationService;

    @Operation(summary = "Lister toutes les expérimentations")
    @GetMapping
    public ResponseEntity<List<ExperimentationDTO>> findAll() {
        return ResponseEntity.ok(experimentationService.findAll());
    }

    @Operation(summary = "Récupérer une expérimentation par son identifiant")
    @GetMapping("/{id}")
    public ResponseEntity<ExperimentationDTO> findById(@PathVariable Long id) {
        return ResponseEntity.ok(experimentationService.findById(id));
    }

    @Operation(summary = "Créer une nouvelle expérimentation")
    @PostMapping
    public ResponseEntity<ExperimentationDTO> create(@Valid @RequestBody ExperimentationDTO dto) {
        ExperimentationDTO cree = experimentationService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(cree);
    }

    @Operation(summary = "Mettre à jour une expérimentation existante")
    @PutMapping("/{id}")
    public ResponseEntity<ExperimentationDTO> update(@PathVariable Long id, @Valid @RequestBody ExperimentationDTO dto) {
        return ResponseEntity.ok(experimentationService.update(id, dto));
    }

    @Operation(summary = "Supprimer une expérimentation")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        experimentationService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
