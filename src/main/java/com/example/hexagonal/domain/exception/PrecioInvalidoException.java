package com.example.hexagonal.domain.exception;

public class PrecioInvalidoException extends RuntimeException {

    public PrecioInvalidoException(String message) {
        super(message);
    }
}
