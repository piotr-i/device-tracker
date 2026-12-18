package com.piotri.devicetracker.exception;

abstract public class DomainException extends Exception {
    public DomainException(String message) {
        super(message);
    }
}
