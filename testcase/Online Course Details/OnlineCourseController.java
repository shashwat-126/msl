package com.example.MsLab_Demo.controller;

import com.example.MsLab_Demo.model.OnlineCourse;
import com.example.MsLab_Demo.service.OnlineCourseService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/onlinecourses")
public class OnlineCourseController {

    private final OnlineCourseService service;

    public OnlineCourseController(OnlineCourseService service) {
        this.service = service;
    }

    @GetMapping
    public List<OnlineCourse> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public OnlineCourse getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public ResponseEntity<OnlineCourse> create(@RequestBody OnlineCourse item) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(item));
    }

    @PutMapping("/{id}")
    public OnlineCourse update(@PathVariable Long id, @RequestBody OnlineCourse item) {
        return service.update(id, item);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
