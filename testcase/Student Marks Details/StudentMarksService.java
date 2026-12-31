package com.example.MsLab_Demo.service;

import com.example.MsLab_Demo.model.StudentMarks;
import com.example.MsLab_Demo.repository.StudentMarksRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class StudentMarksService {

    private final StudentMarksRepository repository;

    public StudentMarksService(StudentMarksRepository repository) {
        this.repository = repository;
    }

    // READ ALL
    public List<StudentMarks> getAll() {
        return repository.findAll();
    }

    // READ ONE
    public StudentMarks getById(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "StudentMarks not found with id " + id));
    }

    // CREATE
    public StudentMarks create(StudentMarks item) {
        item.setId(null);
        return repository.save(item);
    }

    // UPDATE
    public StudentMarks update(Long id, StudentMarks updated) {
        StudentMarks existing = getById(id);
        existing.setStudentName(updated.getStudentName());
        existing.setRollNumber(updated.getRollNumber());
        existing.setSubject(updated.getSubject());
        existing.setMarks(updated.getMarks());
        return repository.save(existing);
    }

    // DELETE
    public void delete(Long id) {
        repository.delete(getById(id));
    }
}
