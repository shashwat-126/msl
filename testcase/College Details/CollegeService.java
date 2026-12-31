package com.example.MsLab_Demo.service;

import com.example.MsLab_Demo.model.College;
import com.example.MsLab_Demo.repository.CollegeRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class CollegeService {

    private final CollegeRepository repository;

    public CollegeService(CollegeRepository repository) {
        this.repository = repository;
    }

    // READ ALL
    public List<College> getAll() {
        return repository.findAll();
    }

    // READ ONE
    public College getById(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "College not found with id " + id));
    }

    // CREATE
    public College create(College item) {
        item.setId(null);
        return repository.save(item);
    }

    // UPDATE
    public College update(Long id, College updated) {
        College existing = getById(id);
        existing.setCollegeName(updated.getCollegeName());
        existing.setUniversity(updated.getUniversity());
        existing.setCity(updated.getCity());
        existing.setCourses(updated.getCourses());
        existing.setPrincipal(updated.getPrincipal());
        return repository.save(existing);
    }

    // DELETE
    public void delete(Long id) {
        repository.delete(getById(id));
    }
}
