package com.joyfe.museumapi.dto;

import com.joyfe.museumapi.model.ExhibitCategory;
import com.joyfe.museumapi.model.ExhibitStatus;

/** Además de los datos de la exposición, devuelve el nombre de su museo. */
public record ExhibitResponse(Long id, String title, ExhibitCategory category, ExhibitStatus status,
                              int year, double insuranceValue, Long museumId, String museumName) {
}
