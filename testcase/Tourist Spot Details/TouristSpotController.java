package com.example.MsLab_Demo.controller;

import com.example.MsLab_Demo.model.TouristSpot;
import com.example.MsLab_Demo.service.TouristSpotService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tourist-spots")
public class TouristSpotController {

    private final TouristSpotService service;

    public TouristSpotController(TouristSpotService service) {
        this.service = service;
    }

    @GetMapping
    public List<TouristSpot> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public TouristSpot getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public ResponseEntity<TouristSpot> create(@RequestBody TouristSpot item) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(item));
    }

    @PutMapping("/{id}")
    public TouristSpot update(@PathVariable Long id, @RequestBody TouristSpot item) {
        return service.update(id, item);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
