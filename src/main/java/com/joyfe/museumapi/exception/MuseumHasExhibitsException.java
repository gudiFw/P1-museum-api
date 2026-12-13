package com.joyfe.museumapi.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class MuseumHasExhibitsException extends DomainException {

    public MuseumHasExhibitsException(Long id) {
        super("No se puede borrar el museo " + id + " porque todavía tiene exposiciones");
    }
}
