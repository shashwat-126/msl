package com.example.MsLab_Demo.service;

import com.example.MsLab_Demo.model.Publisher;
import com.example.MsLab_Demo.repository.PublisherRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class PublisherService {

    private final PublisherRepository repository;

    public PublisherService(PublisherRepository repository) {
        this.repository = repository;
    }

    // READ ALL
    public List<Publisher> getAll() {
        return repository.findAll();
    }

    // READ ONE
    public Publisher getById(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Publisher not found with id " + id));
    }

    // CREATE
    public Publisher create(Publisher item) {
        item.setId(null);
        return repository.save(item);
    }

    // UPDATE
    public Publisher update(Long id, Publisher updated) {
        Publisher existing = getById(id);
        existing.setPublisherName(updated.getPublisherName());
        existing.setCity(updated.getCity());
        existing.setEmail(updated.getEmail());
        existing.setYearEstablished(updated.getYearEstablished());
        return repository.save(existing);
    }

    // DELETE
    public void delete(Long id) {
        repository.delete(getById(id));
    }
}
