package com.example.demo.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.demo.dto.Udto;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<Udto> handleUserNotFound(UserNotFoundException ex) {
        Udto error = new Udto();
        error.setError("User Not Found");
        error.setStatus("404");
        error.setMessage(ex.getMessage()); // Custom message from exception

        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }
}
