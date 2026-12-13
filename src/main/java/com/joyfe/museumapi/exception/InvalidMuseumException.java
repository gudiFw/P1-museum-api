package com.joyfe.museumapi.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class InvalidMuseumException extends DomainException {

    public InvalidMuseumException(String message) {
        super(message);
    }
}
