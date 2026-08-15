package com.labml.mlplatform.controller;

import com.labml.mlplatform.dto.DatasetDTO;
import com.labml.mlplatform.service.DatasetService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/datasets")
@RequiredArgsConstructor
@Tag(name = "Datasets", description = "Gestion des jeux de données")
public class DatasetController {

    private final DatasetService datasetService;

    @Operation(summary = "Lister tous les datasets")
    @GetMapping
    public ResponseEntity<List<DatasetDTO>> findAll() {
        return ResponseEntity.ok(datasetService.findAll());
    }

    @Operation(summary = "Récupérer un dataset par son identifiant")
    @GetMapping("/{id}")
    public ResponseEntity<DatasetDTO> findById(@PathVariable Long id) {
        return ResponseEntity.ok(datasetService.findById(id));
    }

    @Operation(summary = "Créer un nouveau dataset")
    @PostMapping
    public ResponseEntity<DatasetDTO> create(@Valid @RequestBody DatasetDTO dto) {
        DatasetDTO cree = datasetService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(cree);
    }

    @Operation(summary = "Mettre à jour un dataset existant")
    @PutMapping("/{id}")
    public ResponseEntity<DatasetDTO> update(@PathVariable Long id, @Valid @RequestBody DatasetDTO dto) {
        return ResponseEntity.ok(datasetService.update(id, dto));
    }

    @Operation(summary = "Supprimer un dataset")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        datasetService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
