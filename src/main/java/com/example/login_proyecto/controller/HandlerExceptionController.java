package com.example.login_proyecto.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;
import com.example.login_proyecto.entity.dto.Error;
import org.springframework.web.servlet.NoHandlerFoundException;

import java.util.Date;


@RestControllerAdvice
public class HandlerExceptionController {

    //error de ejecucion
    @ExceptionHandler({RuntimeException.class})
    public ResponseEntity<?> divisionByZero(Exception ex){
        Error error = new Error();
        error.setDate(new Date());
        error.setError("Error de ejecución");
        error.setMessage(ex.getMessage());
        error.setStatus(HttpStatus.BAD_REQUEST.value());
        return ResponseEntity.internalServerError().body(error);
    }

    //cuando es incorrecto en password o ussuario
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<Error> responseStatus(ResponseStatusException ex) {

        Error error = new Error();
        error.setDate(new Date());
        error.setError(ex.getStatusCode().toString());
        error.setMessage(ex.getReason());
        error.setStatus(ex.getStatusCode().value());

        return ResponseEntity
                .status(ex.getStatusCode())
                .body(error);
    }

    //cuando es imcorrecto el http
    @ExceptionHandler(NoHandlerFoundException.class)
    public ResponseEntity<Error> notFoundEx(NoHandlerFoundException e){
        Error error = new Error();
        error.setDate(new Date());
        error.setError("Api rest no encontrada");
        error.setMessage(e.getMessage());

        error.setStatus(HttpStatus.NOT_FOUND.value());

        return ResponseEntity.status(404).body(error);
    }

    //cuando no hay nada en el json
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Error> handleValidationErrors(MethodArgumentNotValidException ex) {

        Error error = new Error();
        error.setDate(new Date());
        error.setError("Datos inválidos");

        // Tomamos el primer error (simple y claro)
        String mensaje = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .findFirst()
                .map(err -> err.getDefaultMessage())
                .orElse("Error de validación");

        error.setMessage(mensaje);
        error.setStatus(HttpStatus.BAD_REQUEST.value());

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(error);
    }
}
