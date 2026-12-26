package com.example.hospital.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(AppointmentNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Map<String, String> handleAppointmentNotFound(AppointmentNotFoundException exception) {
        return Map.of("message", exception.getMessage());
    }

    @ExceptionHandler(DuplicateAppointmentException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public Map<String, String> handleDuplicateAppointment(DuplicateAppointmentException exception) {
        return Map.of("message", exception.getMessage());
    }
}
