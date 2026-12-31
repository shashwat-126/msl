package com.example.MsLab_Demo.service;

import com.example.MsLab_Demo.model.TimeTable;
import com.example.MsLab_Demo.repository.TimeTableRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class TimeTableService {

    private final TimeTableRepository repository;

    public TimeTableService(TimeTableRepository repository) {
        this.repository = repository;
    }

    // READ ALL
    public List<TimeTable> getAll() {
        return repository.findAll();
    }

    // READ ONE
    public TimeTable getById(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "TimeTable not found with id " + id));
    }

    // CREATE
    public TimeTable create(TimeTable item) {
        item.setId(null);
        return repository.save(item);
    }

    // UPDATE
    public TimeTable update(Long id, TimeTable updated) {
        TimeTable existing = getById(id);
        existing.setClassName(updated.getClassName());
        existing.setSubject(updated.getSubject());
        existing.setDayOfWeek(updated.getDayOfWeek());
        existing.setStartTime(updated.getStartTime());
        existing.setFaculty(updated.getFaculty());
        return repository.save(existing);
    }

    // DELETE
    public void delete(Long id) {
        repository.delete(getById(id));
    }
}
