package com.example.MsLab_Demo.service;

import com.example.MsLab_Demo.model.Olx;
import com.example.MsLab_Demo.repository.OlxRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class OlxService {

    private final OlxRepository repository;

    public OlxService(OlxRepository repository) {
        this.repository = repository;
    }

    // READ ALL
    public List<Olx> getAll() {
        return repository.findAll();
    }

    // READ ONE
    public Olx getById(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Olx not found with id " + id));
    }

    // CREATE
    public Olx create(Olx item) {
        item.setId(null);
        return repository.save(item);
    }

    // UPDATE
    public Olx update(Long id, Olx updated) {
        Olx existing = getById(id);
        existing.setAdTitle(updated.getAdTitle());
        existing.setCategory(updated.getCategory());
        existing.setPrice(updated.getPrice());
        existing.setSeller(updated.getSeller());
        existing.setCity(updated.getCity());
        return repository.save(existing);
    }

    // DELETE
    public void delete(Long id) {
        repository.delete(getById(id));
    }
}
