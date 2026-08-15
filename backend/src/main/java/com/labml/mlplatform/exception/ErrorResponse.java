package com.labml.mlplatform.exception;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * Structure standardisée des réponses d'erreur renvoyées par l'API.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ErrorResponse {

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime horodatage;

    private int code;

    private String erreur;

    private String message;

    private String chemin;

    /** Détail des erreurs de validation champ -> message, présent uniquement si applicable. */
    private Map<String, String> erreursValidation;
}
