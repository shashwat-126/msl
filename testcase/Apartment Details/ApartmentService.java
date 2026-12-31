package com.example.MsLab_Demo.service;

import com.example.MsLab_Demo.model.Apartment;
import com.example.MsLab_Demo.repository.ApartmentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ApartmentService {

    private final ApartmentRepository repository;

    public ApartmentService(ApartmentRepository repository) {
        this.repository = repository;
    }

    // READ ALL
    public List<Apartment> getAll() {
        return repository.findAll();
    }

    // READ ONE
    public Apartment getById(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Apartment not found with id " + id));
    }

    // CREATE
    public Apartment create(Apartment item) {
        item.setId(null);
        return repository.save(item);
    }

    // UPDATE
    public Apartment update(Long id, Apartment updated) {
        Apartment existing = getById(id);
        existing.setApartmentName(updated.getApartmentName());
        existing.setAddress(updated.getAddress());
        existing.setFlatCount(updated.getFlatCount());
        existing.setBuilder(updated.getBuilder());
        existing.setRent(updated.getRent());
        return repository.save(existing);
    }

    // DELETE
    public void delete(Long id) {
        repository.delete(getById(id));
    }
}
