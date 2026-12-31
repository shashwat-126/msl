package com.example.MsLab_Demo.service;

import com.example.MsLab_Demo.model.Examiner;
import com.example.MsLab_Demo.repository.ExaminerRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ExaminerService {

    private final ExaminerRepository repository;

    public ExaminerService(ExaminerRepository repository) {
        this.repository = repository;
    }

    // READ ALL
    public List<Examiner> getAll() {
        return repository.findAll();
    }

    // READ ONE
    public Examiner getById(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Examiner not found with id " + id));
    }

    // CREATE
    public Examiner create(Examiner item) {
        item.setId(null);
        return repository.save(item);
    }

    // UPDATE
    public Examiner update(Long id, Examiner updated) {
        Examiner existing = getById(id);
        existing.setExaminerName(updated.getExaminerName());
        existing.setSubject(updated.getSubject());
        existing.setDepartment(updated.getDepartment());
        existing.setExperienceYears(updated.getExperienceYears());
        existing.setPhone(updated.getPhone());
        return repository.save(existing);
    }

    // DELETE
    public void delete(Long id) {
        repository.delete(getById(id));
    }
}
