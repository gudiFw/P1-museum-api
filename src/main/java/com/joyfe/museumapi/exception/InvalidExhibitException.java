package com.joyfe.museumapi.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class InvalidExhibitException extends DomainException {

    public InvalidExhibitException(String message) {
        super(message);
    }
}
