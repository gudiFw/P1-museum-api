package com.joyfe.museumapi.controller;

import com.joyfe.museumapi.dto.ExhibitRequest;
import com.joyfe.museumapi.dto.ExhibitResponse;
import com.joyfe.museumapi.dto.ExhibitStatusRequest;
import com.joyfe.museumapi.model.ExhibitCategory;
import com.joyfe.museumapi.service.ExhibitService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/exhibits")
public class ExhibitController {

    private final ExhibitService exhibitService;

    public ExhibitController(ExhibitService exhibitService) {
        this.exhibitService = exhibitService;
    }

    @GetMapping
    public List<ExhibitResponse> findAll(@RequestParam(required = false) ExhibitCategory category,
                                         @RequestParam(required = false) Long museumId) {
        return exhibitService.findAll(category, museumId);
    }

    @GetMapping("/{id}")
    public ExhibitResponse findById(@PathVariable Long id) {
        return exhibitService.findById(id);
    }

    @PostMapping
    public ResponseEntity<ExhibitResponse> create(@RequestBody ExhibitRequest request) {
        ExhibitResponse created = exhibitService.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.id())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }

    @PutMapping("/{id}")
    public ExhibitResponse replace(@PathVariable Long id, @RequestBody ExhibitRequest request) {
        return exhibitService.replace(id, request);
    }

    @PatchMapping("/{id}")
    public ExhibitResponse changeStatus(@PathVariable Long id, @RequestBody ExhibitStatusRequest request) {
        return exhibitService.changeStatus(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        exhibitService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
