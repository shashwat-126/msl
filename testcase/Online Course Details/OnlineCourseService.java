package com.example.MsLab_Demo.service;

import com.example.MsLab_Demo.model.OnlineCourse;
import com.example.MsLab_Demo.repository.OnlineCourseRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class OnlineCourseService {

    private final OnlineCourseRepository repository;

    public OnlineCourseService(OnlineCourseRepository repository) {
        this.repository = repository;
    }

    // READ ALL
    public List<OnlineCourse> getAll() {
        return repository.findAll();
    }

    // READ ONE
    public OnlineCourse getById(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "OnlineCourse not found with id " + id));
    }

    // CREATE
    public OnlineCourse create(OnlineCourse item) {
        item.setId(null);
        return repository.save(item);
    }

    // UPDATE
    public OnlineCourse update(Long id, OnlineCourse updated) {
        OnlineCourse existing = getById(id);
        existing.setCourseName(updated.getCourseName());
        existing.setInstructor(updated.getInstructor());
        existing.setDurationHours(updated.getDurationHours());
        existing.setPrice(updated.getPrice());
        return repository.save(existing);
    }

    // DELETE
    public void delete(Long id) {
        repository.delete(getById(id));
    }
}
