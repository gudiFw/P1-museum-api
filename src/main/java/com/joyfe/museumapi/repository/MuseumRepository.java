package com.joyfe.museumapi.repository;

import com.joyfe.museumapi.model.Museum;

import java.util.Optional;

public interface MuseumRepository extends Repository<Museum, Long> {

    /** Busca por nombre ignorando mayúsculas y espacios en los extremos. */
    Optional<Museum> findByName(String name);
}
