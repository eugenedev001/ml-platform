package com.labml.mlplatform.controller;

import com.labml.mlplatform.dto.ModeleMLDTO;
import com.labml.mlplatform.service.ModeleMLService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/modeles")
@RequiredArgsConstructor
@Tag(name = "ModelesML", description = "Gestion des modèles de Machine Learning")
public class ModeleMLController {

    private final ModeleMLService modeleMLService;

    @Operation(summary = "Lister tous les modèles")
    @GetMapping
    public ResponseEntity<List<ModeleMLDTO>> findAll() {
        return ResponseEntity.ok(modeleMLService.findAll());
    }

    @Operation(summary = "Récupérer un modèle par son identifiant")
    @GetMapping("/{id}")
    public ResponseEntity<ModeleMLDTO> findById(@PathVariable Long id) {
        return ResponseEntity.ok(modeleMLService.findById(id));
    }

    @Operation(summary = "Créer un nouveau modèle")
    @PostMapping
    public ResponseEntity<ModeleMLDTO> create(@Valid @RequestBody ModeleMLDTO dto) {
        ModeleMLDTO cree = modeleMLService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(cree);
    }

    @Operation(summary = "Mettre à jour un modèle existant")
    @PutMapping("/{id}")
    public ResponseEntity<ModeleMLDTO> update(@PathVariable Long id, @Valid @RequestBody ModeleMLDTO dto) {
        return ResponseEntity.ok(modeleMLService.update(id, dto));
    }

    @Operation(summary = "Supprimer un modèle")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        modeleMLService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
