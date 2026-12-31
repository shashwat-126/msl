package com.example.MsLab_Demo.controller;

import com.example.MsLab_Demo.model.TimeTable;
import com.example.MsLab_Demo.service.TimeTableService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/timetables")
public class TimeTableController {

    private final TimeTableService service;

    public TimeTableController(TimeTableService service) {
        this.service = service;
    }

    @GetMapping
    public List<TimeTable> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public TimeTable getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public ResponseEntity<TimeTable> create(@RequestBody TimeTable item) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(item));
    }

    @PutMapping("/{id}")
    public TimeTable update(@PathVariable Long id, @RequestBody TimeTable item) {
        return service.update(id, item);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
