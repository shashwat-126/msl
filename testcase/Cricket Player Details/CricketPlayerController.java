package com.example.MsLab_Demo.controller;

import com.example.MsLab_Demo.model.CricketPlayer;
import com.example.MsLab_Demo.service.CricketPlayerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cricketplayers")
public class CricketPlayerController {

    private final CricketPlayerService service;

    public CricketPlayerController(CricketPlayerService service) {
        this.service = service;
    }

    @GetMapping
    public List<CricketPlayer> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public CricketPlayer getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public ResponseEntity<CricketPlayer> create(@RequestBody CricketPlayer item) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(item));
    }

    @PutMapping("/{id}")
    public CricketPlayer update(@PathVariable Long id, @RequestBody CricketPlayer item) {
        return service.update(id, item);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
