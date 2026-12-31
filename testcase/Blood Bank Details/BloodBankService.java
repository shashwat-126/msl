package com.example.MsLab_Demo.service;

import com.example.MsLab_Demo.model.BloodBank;
import com.example.MsLab_Demo.repository.BloodBankRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class BloodBankService {

    private final BloodBankRepository repository;

    public BloodBankService(BloodBankRepository repository) {
        this.repository = repository;
    }

    // READ ALL
    public List<BloodBank> getAll() {
        return repository.findAll();
    }

    // READ ONE
    public BloodBank getById(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "BloodBank not found with id " + id));
    }

    // CREATE
    public BloodBank create(BloodBank item) {
        item.setId(null);
        return repository.save(item);
    }

    // UPDATE
    public BloodBank update(Long id, BloodBank updated) {
        BloodBank existing = getById(id);
        existing.setName(updated.getName());
        existing.setCity(updated.getCity());
        existing.setBloodGroup(updated.getBloodGroup());
        existing.setUnitsAvailable(updated.getUnitsAvailable());
        existing.setContactNumber(updated.getContactNumber());
        return repository.save(existing);
    }

    // DELETE
    public void delete(Long id) {
        repository.delete(getById(id));
    }
}
