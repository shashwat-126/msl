package com.example.MsLab_Demo.controller;

import com.example.MsLab_Demo.model.Examiner;
import com.example.MsLab_Demo.service.ExaminerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/examiners")
public class ExaminerController {

    private final ExaminerService service;

    public ExaminerController(ExaminerService service) {
        this.service = service;
    }

    @GetMapping
    public List<Examiner> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Examiner getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public ResponseEntity<Examiner> create(@RequestBody Examiner item) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(item));
    }

    @PutMapping("/{id}")
    public Examiner update(@PathVariable Long id, @RequestBody Examiner item) {
        return service.update(id, item);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
