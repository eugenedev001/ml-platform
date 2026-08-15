package com.labml.mlplatform.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * Gestion centralisée des exceptions de l'API : toutes les erreurs renvoyées au client
 * suivent le même format structuré (ErrorResponse).
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleResourceNotFound(ResourceNotFoundException ex,
                                                                  HttpServletRequest request) {
        ErrorResponse error = ErrorResponse.builder()
                .horodatage(LocalDateTime.now())
                .code(HttpStatus.NOT_FOUND.value())
                .erreur(HttpStatus.NOT_FOUND.getReasonPhrase())
                .message(ex.getMessage())
                .chemin(request.getRequestURI())
                .build();
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationErrors(MethodArgumentNotValidException ex,
                                                                  HttpServletRequest request) {
        Map<String, String> erreurs = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(fieldError ->
                erreurs.put(fieldError.getField(), fieldError.getDefaultMessage()));

        ErrorResponse error = ErrorResponse.builder()
                .horodatage(LocalDateTime.now())
                .code(HttpStatus.BAD_REQUEST.value())
                .erreur(HttpStatus.BAD_REQUEST.getReasonPhrase())
                .message("Une ou plusieurs erreurs de validation sont présentes dans la requête")
                .chemin(request.getRequestURI())
                .erreursValidation(erreurs)
                .build();
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponse> handleIllegalArgument(IllegalArgumentException ex,
                                                                 HttpServletRequest request) {
        ErrorResponse error = ErrorResponse.builder()
                .horodatage(LocalDateTime.now())
                .code(HttpStatus.BAD_REQUEST.value())
                .erreur(HttpStatus.BAD_REQUEST.getReasonPhrase())
                .message(ex.getMessage())
                .chemin(request.getRequestURI())
                .build();
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericException(Exception ex,
                                                                  HttpServletRequest request) {
        ErrorResponse error = ErrorResponse.builder()
                .horodatage(LocalDateTime.now())
                .code(HttpStatus.INTERNAL_SERVER_ERROR.value())
                .erreur(HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase())
                .message("Une erreur interne est survenue : " + ex.getMessage())
                .chemin(request.getRequestURI())
                .build();
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }
}
