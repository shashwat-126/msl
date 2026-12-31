package com.example.MsLab_Demo.service;

import com.example.MsLab_Demo.model.Flipkart;
import com.example.MsLab_Demo.repository.FlipkartRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class FlipkartService {

    private final FlipkartRepository repository;

    public FlipkartService(FlipkartRepository repository) {
        this.repository = repository;
    }

    // READ ALL
    public List<Flipkart> getAll() {
        return repository.findAll();
    }

    // READ ONE
    public Flipkart getById(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Flipkart not found with id " + id));
    }

    // CREATE
    public Flipkart create(Flipkart item) {
        item.setId(null);
        return repository.save(item);
    }

    // UPDATE
    public Flipkart update(Long id, Flipkart updated) {
        Flipkart existing = getById(id);
        existing.setProductName(updated.getProductName());
        existing.setCategory(updated.getCategory());
        existing.setPrice(updated.getPrice());
        existing.setSeller(updated.getSeller());
        existing.setStock(updated.getStock());
        return repository.save(existing);
    }

    // DELETE
    public void delete(Long id) {
        repository.delete(getById(id));
    }
}
