package com.labml.mlplatform.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "experimentation")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Experimentation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Le dataset est obligatoire")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "dataset_id", nullable = false)
    private Dataset dataset;

    @NotNull(message = "Le modèle est obligatoire")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "modele_id", nullable = false)
    private ModeleML modele;

    @NotNull(message = "L'accuracy est obligatoire")
    @DecimalMin(value = "0.0", inclusive = true, message = "L'accuracy doit être comprise entre 0 et 1")
    @DecimalMax(value = "1.0", inclusive = true, message = "L'accuracy doit être comprise entre 0 et 1")
    private Double accuracy;

    @NotNull(message = "Le f1Score est obligatoire")
    @DecimalMin(value = "0.0", inclusive = true, message = "Le f1Score doit être compris entre 0 et 1")
    @DecimalMax(value = "1.0", inclusive = true, message = "Le f1Score doit être compris entre 0 et 1")
    @Column(name = "f1_score")
    private Double f1Score;

    @NotNull(message = "La durée d'entraînement est obligatoire")
    @Min(value = 0, message = "La durée d'entraînement doit être positive")
    @Column(name = "duree_entrainement")
    private Integer dureeEntrainement;

    @NotNull(message = "La date d'exécution est obligatoire")
    @Column(name = "date_execution")
    private LocalDate dateExecution;
}
