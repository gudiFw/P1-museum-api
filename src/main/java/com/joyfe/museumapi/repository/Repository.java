package com.joyfe.museumapi.repository;

import java.util.List;
import java.util.Optional;

/** Operaciones básicas que tiene cualquier repositorio del proyecto. */
public interface Repository<T, ID> {

    List<T> findAll();

    Optional<T> findById(ID id);

    /** Si la entidad no tiene id, el repositorio le asigna uno nuevo. */
    T save(T entity);

    void deleteById(ID id);
}
