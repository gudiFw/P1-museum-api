package com.joyfe.museumapi.dto;

import com.joyfe.museumapi.model.MuseumType;

import java.time.LocalDate;

public record MuseumResponse(Long id, String name, String city, double ticketPrice,
                             MuseumType type, LocalDate openingDate, boolean open) {
}
