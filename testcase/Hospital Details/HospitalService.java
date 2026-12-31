package com.example.MsLab_Demo.service;

import com.example.MsLab_Demo.model.Hospital;
import com.example.MsLab_Demo.repository.HospitalRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class HospitalService {

    private final HospitalRepository repository;

    public HospitalService(HospitalRepository repository) {
        this.repository = repository;
    }

    // READ ALL
    public List<Hospital> getAll() {
        return repository.findAll();
    }

    // READ ONE
    public Hospital getById(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Hospital not found with id " + id));
    }

    // CREATE
    public Hospital create(Hospital item) {
        item.setId(null);
        return repository.save(item);
    }

    // UPDATE
    public Hospital update(Long id, Hospital updated) {
        Hospital existing = getById(id);
        existing.setHospitalName(updated.getHospitalName());
        existing.setCity(updated.getCity());
        existing.setSpecialization(updated.getSpecialization());
        existing.setBedCount(updated.getBedCount());
        existing.setPhone(updated.getPhone());
        return repository.save(existing);
    }

    // DELETE
    public void delete(Long id) {
        repository.delete(getById(id));
    }
}
