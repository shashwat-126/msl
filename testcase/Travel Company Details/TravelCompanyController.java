package com.example.MsLab_Demo.controller;

import com.example.MsLab_Demo.model.TravelCompany;
import com.example.MsLab_Demo.service.TravelCompanyService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/travel-companies")
public class TravelCompanyController {

    private final TravelCompanyService service;

    public TravelCompanyController(TravelCompanyService service) {
        this.service = service;
    }

    @GetMapping
    public List<TravelCompany> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public TravelCompany getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public ResponseEntity<TravelCompany> create(@RequestBody TravelCompany item) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(item));
    }

    @PutMapping("/{id}")
    public TravelCompany update(@PathVariable Long id, @RequestBody TravelCompany item) {
        return service.update(id, item);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
