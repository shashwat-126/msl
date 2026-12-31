package com.example.MsLab_Demo.controller;

import com.example.MsLab_Demo.model.BloodBank;
import com.example.MsLab_Demo.service.BloodBankService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bloodbanks")
public class BloodBankController {

    private final BloodBankService service;

    public BloodBankController(BloodBankService service) {
        this.service = service;
    }

    @GetMapping
    public List<BloodBank> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public BloodBank getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public ResponseEntity<BloodBank> create(@RequestBody BloodBank item) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(item));
    }

    @PutMapping("/{id}")
    public BloodBank update(@PathVariable Long id, @RequestBody BloodBank item) {
        return service.update(id, item);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
