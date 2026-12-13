package com.joyfe.museumapi.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class ExhibitNotFoundException extends DomainException {

    public ExhibitNotFoundException(Long id) {
        super("No existe la exposición con id " + id);
    }
}
