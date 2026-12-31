package com.example.MsLab_Demo.service;

import com.example.MsLab_Demo.model.University;
import com.example.MsLab_Demo.repository.UniversityRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class UniversityService {

    private final UniversityRepository repository;

    public UniversityService(UniversityRepository repository) {
        this.repository = repository;
    }

    // READ ALL
    public List<University> getAll() {
        return repository.findAll();
    }

    // READ ONE
    public University getById(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "University not found with id " + id));
    }

    // CREATE
    public University create(University item) {
        item.setId(null);
        return repository.save(item);
    }

    // UPDATE
    public University update(Long id, University updated) {
        University existing = getById(id);
        existing.setUniversityName(updated.getUniversityName());
        existing.setCity(updated.getCity());
        existing.setChancellor(updated.getChancellor());
        existing.setEstablishedYear(updated.getEstablishedYear());
        existing.setCollegesAffiliated(updated.getCollegesAffiliated());
        return repository.save(existing);
    }

    // DELETE
    public void delete(Long id) {
        repository.delete(getById(id));
    }
}
