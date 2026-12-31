package com.example.MsLab_Demo.controller;

import com.example.MsLab_Demo.model.OnlineShopping;
import com.example.MsLab_Demo.service.OnlineShoppingService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/online-shopping")
public class OnlineShoppingController {

    private final OnlineShoppingService service;

    public OnlineShoppingController(OnlineShoppingService service) {
        this.service = service;
    }

    @GetMapping
    public List<OnlineShopping> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public OnlineShopping getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public ResponseEntity<OnlineShopping> create(@RequestBody OnlineShopping item) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(item));
    }

    @PutMapping("/{id}")
    public OnlineShopping update(@PathVariable Long id, @RequestBody OnlineShopping item) {
        return service.update(id, item);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
