package com.joyfe.museumapi.service;

import com.joyfe.museumapi.dto.MuseumRequest;
import com.joyfe.museumapi.dto.MuseumResponse;
import com.joyfe.museumapi.dto.MuseumStatsResponse;
import com.joyfe.museumapi.exception.InvalidMuseumException;
import com.joyfe.museumapi.exception.MuseumHasExhibitsException;
import com.joyfe.museumapi.exception.MuseumNameAlreadyExistsException;
import com.joyfe.museumapi.exception.MuseumNotFoundException;
import com.joyfe.museumapi.mapper.MuseumMapper;
import com.joyfe.museumapi.model.Exhibit;
import com.joyfe.museumapi.model.ExhibitCategory;
import com.joyfe.museumapi.model.Museum;
import com.joyfe.museumapi.repository.ExhibitRepository;
import com.joyfe.museumapi.repository.MuseumRepository;
import org.springframework.stereotype.Service;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class MuseumService {

    private final MuseumRepository museumRepository;
    private final ExhibitRepository exhibitRepository;
    private final MuseumMapper museumMapper;

    public MuseumService(MuseumRepository museumRepository, ExhibitRepository exhibitRepository,
                         MuseumMapper museumMapper) {
        this.museumRepository = museumRepository;
        this.exhibitRepository = exhibitRepository;
        this.museumMapper = museumMapper;
    }

    public List<MuseumResponse> findAll() {
        return museumRepository.findAll().stream()
                .map(museumMapper::toResponse)
                .toList();
    }

    public MuseumResponse findById(Long id) {
        return museumMapper.toResponse(getMuseum(id));
    }

    public MuseumResponse create(MuseumRequest request) {
        validate(request);
        checkNameIsFree(request.name(), null);
        Museum saved = museumRepository.save(museumMapper.toModel(null, request));
        return museumMapper.toResponse(saved);
    }

    public MuseumResponse replace(Long id, MuseumRequest request) {
        getMuseum(id);
        validate(request);
        checkNameIsFree(request.name(), id);
        Museum saved = museumRepository.save(museumMapper.toModel(id, request));
        return museumMapper.toResponse(saved);
    }

    public void delete(Long id) {
        getMuseum(id);
        if (exhibitRepository.existsByMuseumId(id)) {
            throw new MuseumHasExhibitsException(id);
        }
        museumRepository.deleteById(id);
    }

    /** Resumen calculado con Streams de las exposiciones de un museo. */
    public MuseumStatsResponse stats(Long id) {
        Museum museum = getMuseum(id);
        List<Exhibit> exhibits = exhibitRepository.findByMuseumId(id);

        Map<ExhibitCategory, Long> byCategory = exhibits.stream()
                .collect(Collectors.groupingBy(Exhibit::category,
                        () -> new EnumMap<>(ExhibitCategory.class),
                        Collectors.counting()));
        double totalInsurance = exhibits.stream()
                .mapToDouble(Exhibit::insuranceValue)
                .sum();
        double averageYear = exhibits.stream()
                .mapToInt(Exhibit::year)
                .average()
                .orElse(0.0);

        return new MuseumStatsResponse(museum.id(), museum.name(), exhibits.size(), byCategory,
                totalInsurance, Math.round(averageYear * 10) / 10.0);
    }

    private Museum getMuseum(Long id) {
        return museumRepository.findById(id)
                .orElseThrow(() -> new MuseumNotFoundException(id));
    }

    /** 409 si otro museo (distinto de currentId) ya usa ese nombre. */
    private void checkNameIsFree(String name, Long currentId) {
        museumRepository.findByName(name)
                .filter(other -> !other.id().equals(currentId))
                .ifPresent(other -> {
                    throw new MuseumNameAlreadyExistsException(name.trim());
                });
    }

    private void validate(MuseumRequest request) {
        if (request.name() == null || request.name().isBlank()) {
            throw new InvalidMuseumException("El nombre del museo es obligatorio");
        }
        if (request.type() == null) {
            throw new InvalidMuseumException("El tipo de museo es obligatorio");
        }
        if (request.ticketPrice() < 0) {
            throw new InvalidMuseumException("El precio de la entrada no puede ser negativo");
        }
    }
}
