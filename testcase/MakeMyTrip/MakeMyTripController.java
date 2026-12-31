package com.example.MsLab_Demo.controller;

import com.example.MsLab_Demo.model.MakeMyTrip;
import com.example.MsLab_Demo.service.MakeMyTripService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/makemytrip")
public class MakeMyTripController {

    private final MakeMyTripService service;

    public MakeMyTripController(MakeMyTripService service) {
        this.service = service;
    }

    @GetMapping
    public List<MakeMyTrip> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public MakeMyTrip getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public ResponseEntity<MakeMyTrip> create(@RequestBody MakeMyTrip item) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(item));
    }

    @PutMapping("/{id}")
    public MakeMyTrip update(@PathVariable Long id, @RequestBody MakeMyTrip item) {
        return service.update(id, item);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
