package com.piotri.devicetracker.service.exception;

abstract public class DomainException extends Exception {
    public DomainException(String message) {
        super(message);
    }
}
