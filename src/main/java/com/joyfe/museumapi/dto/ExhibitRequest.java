package com.joyfe.museumapi.dto;

import com.joyfe.museumapi.model.ExhibitCategory;
import com.joyfe.museumapi.model.ExhibitStatus;

/** Cuerpo de POST y PUT de exposiciones. El museumId va en el cuerpo; el id no. */
public record ExhibitRequest(String title, ExhibitCategory category, ExhibitStatus status,
                             int year, double insuranceValue, Long museumId) {
}
