package com.example.MsLab_Demo.controller;

import com.example.MsLab_Demo.model.TouristPlace;
import com.example.MsLab_Demo.service.TouristPlaceService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tourist-places")
public class TouristPlaceController {

    private final TouristPlaceService service;

    public TouristPlaceController(TouristPlaceService service) {
        this.service = service;
    }

    @GetMapping
    public List<TouristPlace> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public TouristPlace getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public ResponseEntity<TouristPlace> create(@RequestBody TouristPlace item) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(item));
    }

    @PutMapping("/{id}")
    public TouristPlace update(@PathVariable Long id, @RequestBody TouristPlace item) {
        return service.update(id, item);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
