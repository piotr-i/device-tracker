package com.piotri.devicetracker.controller;

import com.piotri.devicetracker.exception.DomainEntityNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ErrorHandler {

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public String handleMethodArgumentNotValidException(MethodArgumentNotValidException ex) {
        StringBuilder message = new StringBuilder();
        message.append("Validation failed:\n");
        ex.getBindingResult().getFieldErrors().forEach((error) -> {
            message.append(error.getField() + ": " + error.getDefaultMessage() + "\n");
        });
        return message.toString();
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public String handleHttpMessageNotReadableException(HttpMessageNotReadableException ex) {
        return "Malformed data received";
    }

    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ExceptionHandler(DomainEntityNotFoundException.class)
    public String handleDomainEntityNotFound() {
        return "Related value not found";
    }

    @ResponseStatus(HttpStatus.UNPROCESSABLE_CONTENT)
    @ExceptionHandler(Exception.class)
    public String handleAll() {
        return "Not supported";
    }
}
