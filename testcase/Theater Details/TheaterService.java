package com.example.MsLab_Demo.service;

import com.example.MsLab_Demo.model.Theater;
import com.example.MsLab_Demo.repository.TheaterRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class TheaterService {

    private final TheaterRepository repository;

    public TheaterService(TheaterRepository repository) {
        this.repository = repository;
    }

    // READ ALL
    public List<Theater> getAll() {
        return repository.findAll();
    }

    // READ ONE
    public Theater getById(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Theater not found with id " + id));
    }

    // CREATE
    public Theater create(Theater item) {
        item.setId(null);
        return repository.save(item);
    }

    // UPDATE
    public Theater update(Long id, Theater updated) {
        Theater existing = getById(id);
        existing.setTheaterName(updated.getTheaterName());
        existing.setCity(updated.getCity());
        existing.setScreens(updated.getScreens());
        existing.setSeatingCapacity(updated.getSeatingCapacity());
        existing.setPhone(updated.getPhone());
        return repository.save(existing);
    }

    // DELETE
    public void delete(Long id) {
        repository.delete(getById(id));
    }
}
