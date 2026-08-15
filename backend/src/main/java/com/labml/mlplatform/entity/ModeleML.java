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
@Table(name = "modele_ml")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ModeleML {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Le nom du modèle est obligatoire")
    @Size(max = 150, message = "Le nom ne doit pas dépasser 150 caractères")
    @Column(nullable = false, length = 150)
    private String nom;

    @NotNull(message = "Le type du modèle est obligatoire")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TypeModele type;

    @NotBlank(message = "L'algorithme est obligatoire")
    @Size(max = 150, message = "L'algorithme ne doit pas dépasser 150 caractères")
    @Column(nullable = false, length = 150)
    private String algorithme;

    @NotBlank(message = "La version est obligatoire")
    @Size(max = 30, message = "La version ne doit pas dépasser 30 caractères")
    @Column(nullable = false, length = 30)
    private String version;

    @NotNull(message = "La date de création est obligatoire")
    @Column(name = "date_creation")
    private LocalDate dateCreation;

    @JsonIgnore
    @Builder.Default
    @OneToMany(mappedBy = "modele", cascade = CascadeType.ALL, orphanRemoval = false, fetch = FetchType.LAZY)
    private List<Experimentation> experimentations = new ArrayList<>();
}
