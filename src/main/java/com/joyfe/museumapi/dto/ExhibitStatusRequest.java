package com.joyfe.museumapi.dto;

import com.joyfe.museumapi.model.ExhibitStatus;

/** Cuerpo del PATCH: solo cambia el estado. */
public record ExhibitStatusRequest(ExhibitStatus status) {
}
