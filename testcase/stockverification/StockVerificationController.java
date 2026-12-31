package com.example.MsLab_Demo.stockverification;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/api/stock-verifications")
public class StockVerificationController {

    private final StockVerificationService service;

    public StockVerificationController(StockVerificationService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public StockVerification create(@RequestBody StockVerification stockVerification) {
        return service.create(stockVerification);
    }

    @GetMapping
    public List<StockVerification> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public StockVerification getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public StockVerification update(@PathVariable Long id, @RequestBody StockVerification stockVerification) {
        return service.update(id, stockVerification);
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
