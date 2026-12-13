package com.joyfe.museumapi.dto;

import com.joyfe.museumapi.model.MuseumType;

import java.time.LocalDate;

/** Cuerpo de POST y PUT de museos. No lleva id: lo genera el repositorio. */
public record MuseumRequest(String name, String city, double ticketPrice,
                            MuseumType type, LocalDate openingDate, boolean open) {
}
