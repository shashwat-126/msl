package com.example.MsLab_Demo.controller;

import com.example.MsLab_Demo.model.StudentMarks;
import com.example.MsLab_Demo.service.StudentMarksService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/studentmarks")
public class StudentMarksController {

    private final StudentMarksService service;

    public StudentMarksController(StudentMarksService service) {
        this.service = service;
    }

    @GetMapping
    public List<StudentMarks> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public StudentMarks getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public ResponseEntity<StudentMarks> create(@RequestBody StudentMarks item) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(item));
    }

    @PutMapping("/{id}")
    public StudentMarks update(@PathVariable Long id, @RequestBody StudentMarks item) {
        return service.update(id, item);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
