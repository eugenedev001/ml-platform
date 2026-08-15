package com.labml.mlplatform.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * DTO utilisé en entrée (création/modification, via datasetId/modeleId) et en sortie
 * (avec les libellés du dataset et du modèle liés) pour l'entité Experimentation.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ExperimentationDTO {

    private Long id;

    @NotNull(message = "L'identifiant du dataset est obligatoire")
    private Long datasetId;

    /** Nom du dataset lié — renseigné uniquement en sortie (lecture seule). */
    private String datasetNom;

    @NotNull(message = "L'identifiant du modèle est obligatoire")
    private Long modeleId;

    /** Nom du modèle lié — renseigné uniquement en sortie (lecture seule). */
    private String modeleNom;

    @NotNull(message = "L'accuracy est obligatoire")
    @DecimalMin(value = "0.0", message = "L'accuracy doit être comprise entre 0 et 1")
    @DecimalMax(value = "1.0", message = "L'accuracy doit être comprise entre 0 et 1")
    private Double accuracy;

    @NotNull(message = "Le f1Score est obligatoire")
    @DecimalMin(value = "0.0", message = "Le f1Score doit être compris entre 0 et 1")
    @DecimalMax(value = "1.0", message = "Le f1Score doit être compris entre 0 et 1")
    private Double f1Score;

    @NotNull(message = "La durée d'entraînement est obligatoire")
    @Min(value = 0, message = "La durée d'entraînement doit être positive")
    private Integer dureeEntrainement;

    @NotNull(message = "La date d'exécution est obligatoire")
    private LocalDate dateExecution;
}
