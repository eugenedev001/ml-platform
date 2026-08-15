package com.labml.mlplatform.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "dataset")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Dataset {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Le nom du dataset est obligatoire")
    @Size(max = 150, message = "Le nom ne doit pas dépasser 150 caractères")
    @Column(nullable = false, length = 150)
    private String nom;

    @Size(max = 2000, message = "La description ne doit pas dépasser 2000 caractères")
    @Column(length = 2000)
    private String description;

    @Size(max = 200, message = "La source ne doit pas dépasser 200 caractères")
    private String source;

    @NotNull(message = "Le nombre d'observations est obligatoire")
    @Min(value = 0, message = "Le nombre d'observations doit être positif")
    @Column(name = "nombre_observations")
    private Integer nombreObservations;

    @NotNull(message = "Le format du dataset est obligatoire")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private FormatDataset format;

    @NotNull(message = "La date d'ajout est obligatoire")
    @Column(name = "date_ajout")
    private LocalDate dateAjout;

    @JsonIgnore
    @Builder.Default
    @OneToMany(mappedBy = "dataset", cascade = CascadeType.ALL, orphanRemoval = false, fetch = FetchType.LAZY)
    private List<Experimentation> experimentations = new ArrayList<>();
}
