package com.labml.mlplatform.dto;

import com.labml.mlplatform.entity.FormatDataset;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * DTO utilisé en entrée (création/modification) et en sortie pour l'entité Dataset.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DatasetDTO {

    private Long id;

    @NotBlank(message = "Le nom du dataset est obligatoire")
    @Size(max = 150, message = "Le nom ne doit pas dépasser 150 caractères")
    private String nom;

    @Size(max = 2000, message = "La description ne doit pas dépasser 2000 caractères")
    private String description;

    @Size(max = 200, message = "La source ne doit pas dépasser 200 caractères")
    private String source;

    @NotNull(message = "Le nombre d'observations est obligatoire")
    @Min(value = 0, message = "Le nombre d'observations doit être positif")
    private Integer nombreObservations;

    @NotNull(message = "Le format du dataset est obligatoire")
    private FormatDataset format;

    @NotNull(message = "La date d'ajout est obligatoire")
    private LocalDate dateAjout;

    /** Nombre d'expérimentations liées à ce dataset (information calculée, lecture seule). */
    private Integer nombreExperimentations;
}
