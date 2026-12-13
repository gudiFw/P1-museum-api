package com.joyfe.museumapi.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class MuseumNotFoundException extends DomainException {

    public MuseumNotFoundException(Long id) {
        super("No existe el museo con id " + id);
    }
}
