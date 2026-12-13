package com.joyfe.museumapi.model;

/** Recurso secundario: pertenece a un museo (museumId). */
public record Exhibit(Long id, String title, ExhibitCategory category, ExhibitStatus status,
                      int year, double insuranceValue, Long museumId) {
}
