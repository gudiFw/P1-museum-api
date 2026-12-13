package com.joyfe.museumapi.model;

import java.time.LocalDate;

/** Recurso principal: texto, número, enum, fecha y boolean (además del id). */
public record Museum(Long id, String name, String city, double ticketPrice,
                     MuseumType type, LocalDate openingDate, boolean open) {
}
