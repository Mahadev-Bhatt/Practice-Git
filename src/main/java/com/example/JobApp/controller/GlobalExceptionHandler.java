package com.example.JobApp.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler{
    @ExceptionHandler(PortNotFoundException.class)
    public ResponseEntity<String> handlePortNotfoundException(PortNotFoundException e){


        return ResponseEntity.status(404).body(e.getMessage());
    }


}
