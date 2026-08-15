package com.labml.mlplatform.exception;

/**
 * Levée lorsqu'une ressource (Dataset, ModeleML, Experimentation) demandée n'existe pas.
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }

    public static ResourceNotFoundException of(String entite, Long id) {
        return new ResourceNotFoundException(entite + " introuvable avec l'id : " + id);
    }
}
