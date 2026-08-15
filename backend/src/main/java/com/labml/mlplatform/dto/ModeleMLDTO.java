package com.labml.mlplatform.dto;

import com.labml.mlplatform.entity.TypeModele;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * DTO utilisé en entrée (création/modification) et en sortie pour l'entité ModeleML.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ModeleMLDTO {

    private Long id;

    @NotBlank(message = "Le nom du modèle est obligatoire")
    @Size(max = 150, message = "Le nom ne doit pas dépasser 150 caractères")
    private String nom;

    @NotNull(message = "Le type du modèle est obligatoire")
    private TypeModele type;

    @NotBlank(message = "L'algorithme est obligatoire")
    @Size(max = 150, message = "L'algorithme ne doit pas dépasser 150 caractères")
    private String algorithme;

    @NotBlank(message = "La version est obligatoire")
    @Size(max = 30, message = "La version ne doit pas dépasser 30 caractères")
    private String version;

    @NotNull(message = "La date de création est obligatoire")
    private LocalDate dateCreation;

    /** Nombre d'expérimentations liées à ce modèle (information calculée, lecture seule). */
    private Integer nombreExperimentations;
}
