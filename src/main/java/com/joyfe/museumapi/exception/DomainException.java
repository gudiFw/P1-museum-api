package com.joyfe.museumapi.exception;

/** Excepción base de todos los errores de negocio de la API. */
public abstract class DomainException extends RuntimeException {

    protected DomainException(String message) {
        super(message);
    }
}
