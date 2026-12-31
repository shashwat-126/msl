package com.example.MsLab_Demo.controller;

import com.example.MsLab_Demo.model.ElectionCandidate;
import com.example.MsLab_Demo.service.ElectionCandidateService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/election-candidates")
public class ElectionCandidateController {

    private final ElectionCandidateService service;

    public ElectionCandidateController(ElectionCandidateService service) {
        this.service = service;
    }

    @GetMapping
    public List<ElectionCandidate> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ElectionCandidate getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public ResponseEntity<ElectionCandidate> create(@RequestBody ElectionCandidate item) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(item));
    }

    @PutMapping("/{id}")
    public ElectionCandidate update(@PathVariable Long id, @RequestBody ElectionCandidate item) {
        return service.update(id, item);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
