package com.joyfe.museumapi.repository;

import com.joyfe.museumapi.model.Exhibit;

import java.util.List;

public interface ExhibitRepository extends Repository<Exhibit, Long> {

    List<Exhibit> findByMuseumId(Long museumId);

    boolean existsByMuseumId(Long museumId);
}
