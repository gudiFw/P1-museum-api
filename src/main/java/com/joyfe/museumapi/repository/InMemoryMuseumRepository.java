package com.joyfe.museumapi.repository;

import com.joyfe.museumapi.model.Museum;
import org.springframework.stereotype.Component;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Component
public class InMemoryMuseumRepository implements MuseumRepository {

    private final Map<Long, Museum> museums = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong();

    private Long nextId() {
        return sequence.incrementAndGet();
    }

    @Override
    public List<Museum> findAll() {
        return museums.values().stream()
                .sorted(Comparator.comparing(Museum::id))
                .toList();
    }

    @Override
    public Optional<Museum> findById(Long id) {
        return Optional.ofNullable(museums.get(id));
    }

    @Override
    public Museum save(Museum museum) {
        Long id = museum.id() != null ? museum.id() : nextId();
        Museum stored = new Museum(id, museum.name(), museum.city(), museum.ticketPrice(),
                museum.type(), museum.openingDate(), museum.open());
        museums.put(id, stored);
        return stored;
    }

    @Override
    public void deleteById(Long id) {
        museums.remove(id);
    }

    @Override
    public Optional<Museum> findByName(String name) {
        String wanted = name.trim();
        return museums.values().stream()
                .filter(museum -> museum.name().equalsIgnoreCase(wanted))
                .findFirst();
    }
}
