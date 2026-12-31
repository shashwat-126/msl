package com.example.MsLab_Demo.service;

import com.example.MsLab_Demo.model.School;
import com.example.MsLab_Demo.repository.SchoolRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class SchoolService {

    private final SchoolRepository repository;

    public SchoolService(SchoolRepository repository) {
        this.repository = repository;
    }

    // READ ALL
    public List<School> getAll() {
        return repository.findAll();
    }

    // READ ONE
    public School getById(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "School not found with id " + id));
    }

    // CREATE
    public School create(School item) {
        item.setId(null);
        return repository.save(item);
    }

    // UPDATE
    public School update(Long id, School updated) {
        School existing = getById(id);
        existing.setSchoolName(updated.getSchoolName());
        existing.setBoard(updated.getBoard());
        existing.setAddress(updated.getAddress());
        existing.setPrincipal(updated.getPrincipal());
        existing.setStudentCount(updated.getStudentCount());
        return repository.save(existing);
    }

    // DELETE
    public void delete(Long id) {
        repository.delete(getById(id));
    }
}
