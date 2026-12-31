package com.example.MsLab_Demo.busdepot;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/api/bus-depots")
public class BusDepotController {

    private final BusDepotService service;

    public BusDepotController(BusDepotService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BusDepot create(@RequestBody BusDepot busDepot) {
        return service.create(busDepot);
    }

    @GetMapping
    public List<BusDepot> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public BusDepot getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public BusDepot update(@PathVariable Long id, @RequestBody BusDepot busDepot) {
        return service.update(id, busDepot);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @ExceptionHandler(NoSuchElementException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String handleNotFound(NoSuchElementException ex) {
        return ex.getMessage();
    }
}
