package com.joyfe.museumapi.repository;

import com.joyfe.museumapi.model.Exhibit;
import org.springframework.stereotype.Component;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Component
public class InMemoryExhibitRepository implements ExhibitRepository {

    private final Map<Long, Exhibit> exhibits = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong();

    private Long nextId() {
        return sequence.incrementAndGet();
    }

    @Override
    public List<Exhibit> findAll() {
        return exhibits.values().stream()
                .sorted(Comparator.comparing(Exhibit::id))
                .toList();
    }

    @Override
    public Optional<Exhibit> findById(Long id) {
        return Optional.ofNullable(exhibits.get(id));
    }

    @Override
    public Exhibit save(Exhibit exhibit) {
        Long id = exhibit.id() != null ? exhibit.id() : nextId();
        Exhibit stored = new Exhibit(id, exhibit.title(), exhibit.category(), exhibit.status(),
                exhibit.year(), exhibit.insuranceValue(), exhibit.museumId());
        exhibits.put(id, stored);
        return stored;
    }

    @Override
    public void deleteById(Long id) {
        exhibits.remove(id);
    }

    @Override
    public List<Exhibit> findByMuseumId(Long museumId) {
        return findAll().stream()
                .filter(exhibit -> exhibit.museumId().equals(museumId))
                .toList();
    }

    @Override
    public boolean existsByMuseumId(Long museumId) {
        return exhibits.values().stream()
                .anyMatch(exhibit -> exhibit.museumId().equals(museumId));
    }
}
