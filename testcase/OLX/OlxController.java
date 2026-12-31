package com.example.MsLab_Demo.controller;

import com.example.MsLab_Demo.model.Olx;
import com.example.MsLab_Demo.service.OlxService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/olx")
public class OlxController {

    private final OlxService service;

    public OlxController(OlxService service) {
        this.service = service;
    }

    @GetMapping
    public List<Olx> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Olx getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public ResponseEntity<Olx> create(@RequestBody Olx item) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(item));
    }

    @PutMapping("/{id}")
    public Olx update(@PathVariable Long id, @RequestBody Olx item) {
        return service.update(id, item);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
