package com.joyfe.museumapi.controller;

import com.joyfe.museumapi.dto.ExhibitResponse;
import com.joyfe.museumapi.dto.MuseumRequest;
import com.joyfe.museumapi.dto.MuseumResponse;
import com.joyfe.museumapi.dto.MuseumStatsResponse;
import com.joyfe.museumapi.service.ExhibitService;
import com.joyfe.museumapi.service.MuseumService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/museums")
public class MuseumController {

    private final MuseumService museumService;
    private final ExhibitService exhibitService;

    public MuseumController(MuseumService museumService, ExhibitService exhibitService) {
        this.museumService = museumService;
        this.exhibitService = exhibitService;
    }

    @GetMapping
    public List<MuseumResponse> findAll() {
        return museumService.findAll();
    }

    @GetMapping("/{id}")
    public MuseumResponse findById(@PathVariable Long id) {
        return museumService.findById(id);
    }

    @PostMapping
    public ResponseEntity<MuseumResponse> create(@RequestBody MuseumRequest request) {
        MuseumResponse created = museumService.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.id())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }

    @PutMapping("/{id}")
    public MuseumResponse replace(@PathVariable Long id, @RequestBody MuseumRequest request) {
        return museumService.replace(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        museumService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/exhibits")
    public List<ExhibitResponse> findExhibits(@PathVariable Long id) {
        return exhibitService.findByMuseum(id);
    }

    @GetMapping("/{id}/stats")
    public MuseumStatsResponse stats(@PathVariable Long id) {
        return museumService.stats(id);
    }
}
