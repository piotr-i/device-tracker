package com.piotri.devicetracker.controller;

import com.piotri.devicetracker.entity.exception.DomainEntityNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ErrorHandler {

    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ExceptionHandler(DomainEntityNotFoundException.class)
    public String handleDomainEntityNotFound() {
        return "Not found";
    }

    @ResponseStatus(HttpStatus.UNPROCESSABLE_CONTENT)
    @ExceptionHandler(Exception.class)
    public String handleAll() {
        return "Not supported";
    }
}
