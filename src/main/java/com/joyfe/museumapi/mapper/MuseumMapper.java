package com.joyfe.museumapi.mapper;

import com.joyfe.museumapi.dto.MuseumRequest;
import com.joyfe.museumapi.dto.MuseumResponse;
import com.joyfe.museumapi.model.Museum;
import org.springframework.stereotype.Component;

@Component
public class MuseumMapper {

    /** El id es null al crear (lo asigna el repositorio) y el de la URL al reemplazar. */
    public Museum toModel(Long id, MuseumRequest request) {
        return new Museum(id, request.name().trim(), request.city(), request.ticketPrice(),
                request.type(), request.openingDate(), request.open());
    }

    public MuseumResponse toResponse(Museum museum) {
        return new MuseumResponse(museum.id(), museum.name(), museum.city(), museum.ticketPrice(),
                museum.type(), museum.openingDate(), museum.open());
    }
}
