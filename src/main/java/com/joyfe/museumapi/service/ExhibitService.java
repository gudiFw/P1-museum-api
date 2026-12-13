package com.joyfe.museumapi.service;

import com.joyfe.museumapi.dto.ExhibitRequest;
import com.joyfe.museumapi.dto.ExhibitResponse;
import com.joyfe.museumapi.dto.ExhibitStatusRequest;
import com.joyfe.museumapi.exception.ExhibitNotFoundException;
import com.joyfe.museumapi.exception.InvalidExhibitException;
import com.joyfe.museumapi.exception.MuseumNotFoundException;
import com.joyfe.museumapi.mapper.ExhibitMapper;
import com.joyfe.museumapi.model.Exhibit;
import com.joyfe.museumapi.model.ExhibitCategory;
import com.joyfe.museumapi.model.Museum;
import com.joyfe.museumapi.repository.ExhibitRepository;
import com.joyfe.museumapi.repository.MuseumRepository;
import org.springframework.stereotype.Service;

import java.time.Year;
import java.util.List;

@Service
public class ExhibitService {

    private final ExhibitRepository exhibitRepository;
    private final MuseumRepository museumRepository;
    private final ExhibitMapper exhibitMapper;

    public ExhibitService(ExhibitRepository exhibitRepository, MuseumRepository museumRepository,
                          ExhibitMapper exhibitMapper) {
        this.exhibitRepository = exhibitRepository;
        this.museumRepository = museumRepository;
        this.exhibitMapper = exhibitMapper;
    }

    /** Filtros opcionales: sin ninguno salen todas; con los dos, se combinan. */
    public List<ExhibitResponse> findAll(ExhibitCategory category, Long museumId) {
        return exhibitRepository.findAll().stream()
                .filter(exhibit -> category == null || exhibit.category() == category)
                .filter(exhibit -> museumId == null || exhibit.museumId().equals(museumId))
                .map(this::toResponse)
                .toList();
    }

    public List<ExhibitResponse> findByMuseum(Long museumId) {
        getMuseum(museumId);
        return exhibitRepository.findByMuseumId(museumId).stream()
                .map(this::toResponse)
                .toList();
    }

    public ExhibitResponse findById(Long id) {
        return toResponse(getExhibit(id));
    }

    public ExhibitResponse create(ExhibitRequest request) {
        validate(request);
        getMuseum(request.museumId());
        Exhibit saved = exhibitRepository.save(exhibitMapper.toModel(null, request));
        return toResponse(saved);
    }

    public ExhibitResponse replace(Long id, ExhibitRequest request) {
        getExhibit(id);
        validate(request);
        getMuseum(request.museumId());
        Exhibit saved = exhibitRepository.save(exhibitMapper.toModel(id, request));
        return toResponse(saved);
    }

    public ExhibitResponse changeStatus(Long id, ExhibitStatusRequest request) {
        Exhibit current = getExhibit(id);
        if (request.status() == null) {
            throw new InvalidExhibitException("El estado es obligatorio");
        }
        Exhibit updated = new Exhibit(current.id(), current.title(), current.category(), request.status(),
                current.year(), current.insuranceValue(), current.museumId());
        return toResponse(exhibitRepository.save(updated));
    }

    public void delete(Long id) {
        getExhibit(id);
        exhibitRepository.deleteById(id);
    }

    private Exhibit getExhibit(Long id) {
        return exhibitRepository.findById(id)
                .orElseThrow(() -> new ExhibitNotFoundException(id));
    }

    private Museum getMuseum(Long id) {
        return museumRepository.findById(id)
                .orElseThrow(() -> new MuseumNotFoundException(id));
    }

    private ExhibitResponse toResponse(Exhibit exhibit) {
        String museumName = museumRepository.findById(exhibit.museumId())
                .map(Museum::name)
                .orElse("(museo desconocido)");
        return exhibitMapper.toResponse(exhibit, museumName);
    }

    /** Reglas que dan 400. */
    private void validate(ExhibitRequest request) {
        if (request.title() == null || request.title().isBlank()) {
            throw new InvalidExhibitException("El título de la exposición es obligatorio");
        }
        if (request.category() == null) {
            throw new InvalidExhibitException("La categoría es obligatoria");
        }
        if (request.museumId() == null) {
            throw new InvalidExhibitException("El id del museo es obligatorio");
        }
        if (request.insuranceValue() < 0) {
            throw new InvalidExhibitException("El valor asegurado no puede ser negativo");
        }
        if (request.year() > Year.now().getValue()) {
            throw new InvalidExhibitException("El año de la obra no puede estar en el futuro");
        }
    }
}
