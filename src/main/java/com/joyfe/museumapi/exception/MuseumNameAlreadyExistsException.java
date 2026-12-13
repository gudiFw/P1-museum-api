package com.joyfe.museumapi.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class MuseumNameAlreadyExistsException extends DomainException {

    public MuseumNameAlreadyExistsException(String name) {
        super("Ya existe un museo con el nombre \"" + name + "\"");
    }
}
