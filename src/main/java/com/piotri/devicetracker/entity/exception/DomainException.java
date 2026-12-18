package com.piotri.devicetracker.entity.exception;

abstract public class DomainException extends Exception {
    public DomainException(String message) {
        super(message);
    }
}
