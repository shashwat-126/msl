package com.example.MsLab_Demo.stationerystock;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/api/stationery-stocks")
public class StationeryStockController {

    private final StationeryStockService service;

    public StationeryStockController(StationeryStockService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public StationeryStock create(@RequestBody StationeryStock stationeryStock) {
        return service.create(stationeryStock);
    }

    @GetMapping
    public List<StationeryStock> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public StationeryStock getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public StationeryStock update(@PathVariable Long id, @RequestBody StationeryStock stationeryStock) {
        return service.update(id, stationeryStock);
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
