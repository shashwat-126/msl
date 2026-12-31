package com.example.MsLab_Demo.controller;

import com.example.MsLab_Demo.model.AirTicket;
import com.example.MsLab_Demo.service.AirTicketService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/air-tickets")
public class AirTicketController {

    private final AirTicketService service;

    public AirTicketController(AirTicketService service) {
        this.service = service;
    }

    @GetMapping
    public List<AirTicket> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public AirTicket getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public ResponseEntity<AirTicket> create(@RequestBody AirTicket item) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(item));
    }

    @PutMapping("/{id}")
    public AirTicket update(@PathVariable Long id, @RequestBody AirTicket item) {
        return service.update(id, item);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
