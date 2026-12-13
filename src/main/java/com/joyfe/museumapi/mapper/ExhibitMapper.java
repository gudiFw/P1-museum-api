package com.joyfe.museumapi.mapper;

import com.joyfe.museumapi.dto.ExhibitRequest;
import com.joyfe.museumapi.dto.ExhibitResponse;
import com.joyfe.museumapi.model.Exhibit;
import com.joyfe.museumapi.model.ExhibitStatus;
import org.springframework.stereotype.Component;

@Component
public class ExhibitMapper {

    /** Si no se indica estado, la exposición nace expuesta (ON_DISPLAY). */
    public Exhibit toModel(Long id, ExhibitRequest request) {
        ExhibitStatus status = request.status() != null ? request.status() : ExhibitStatus.ON_DISPLAY;
        return new Exhibit(id, request.title().trim(), request.category(), status,
                request.year(), request.insuranceValue(), request.museumId());
    }

    public ExhibitResponse toResponse(Exhibit exhibit, String museumName) {
        return new ExhibitResponse(exhibit.id(), exhibit.title(), exhibit.category(), exhibit.status(),
                exhibit.year(), exhibit.insuranceValue(), exhibit.museumId(), museumName);
    }
}
