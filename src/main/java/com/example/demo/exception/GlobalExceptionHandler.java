package com.example.demo.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.bind.MethodArgumentNotValidException;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

  // MANEJADOR 1: Para cuando un recurso no existe (ID inexistente)
  @ExceptionHandler(ResourceNotFoundException.class)
  public ResponseEntity<ErrorMessage> handleResourceNotFoundException(ResourceNotFoundException ex, WebRequest request) {

    ErrorMessage description = new ErrorMessage(
            LocalDateTime.now(),
            HttpStatus.NOT_FOUND.value(),
            "Not Found",
            ex.getMessage(),
            request.getDescription(false).replace("uri=", "")
    );

    return new ResponseEntity<>(description, HttpStatus.NOT_FOUND);
  }

  // MANEJADOR 2: Para cuando las validaciones fallan (Campos vacíos o cortos)
  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<ErrorMessage> handleValidationException(MethodArgumentNotValidException ex, WebRequest request) {

    // Aquí es donde usas Streams para juntar los errores en un solo texto
    String errorMessage = ex.getBindingResult().getFieldErrors()
            .stream()
            .map(error -> error.getDefaultMessage())
            .collect(Collectors.joining(", "));

    ErrorMessage description = new ErrorMessage(
            LocalDateTime.now(),
            HttpStatus.BAD_REQUEST.value(),
            "Bad Request",
            errorMessage,
            request.getDescription(false).replace("uri=", "")
    );

    return new ResponseEntity<>(description, HttpStatus.BAD_REQUEST);
  }
}