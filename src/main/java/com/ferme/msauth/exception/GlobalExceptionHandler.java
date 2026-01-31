package com.ferme.msauth.exception;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.ferme.msauth.dto.ApiResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    public ApiResponse<String> handleRuntime(RuntimeException ex) {
        return new ApiResponse<>(-1, ex.getMessage());
    }

    @ExceptionHandler(Exception.class)
    public ApiResponse<String> handleGeneral(Exception ex) {
        return new ApiResponse<>(-1, "Erreur serveur");
    }
}
