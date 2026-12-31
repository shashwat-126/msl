package com.example.MsLab_Demo.controller;

import com.example.MsLab_Demo.model.ResearchScholar;
import com.example.MsLab_Demo.service.ResearchScholarService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/research-scholars")
public class ResearchScholarController {

    private final ResearchScholarService service;

    public ResearchScholarController(ResearchScholarService service) {
        this.service = service;
    }

    @GetMapping
    public List<ResearchScholar> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResearchScholar getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public ResponseEntity<ResearchScholar> create(@RequestBody ResearchScholar item) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(item));
    }

    @PutMapping("/{id}")
    public ResearchScholar update(@PathVariable Long id, @RequestBody ResearchScholar item) {
        return service.update(id, item);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
