package com.example.MsLab_Demo.service;

import com.example.MsLab_Demo.model.Airport;
import com.example.MsLab_Demo.repository.AirportRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class AirportService {

    private final AirportRepository repository;

    public AirportService(AirportRepository repository) {
        this.repository = repository;
    }

    // READ ALL
    public List<Airport> getAll() {
        return repository.findAll();
    }

    // READ ONE
    public Airport getById(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Airport not found with id " + id));
    }

    // CREATE
    public Airport create(Airport item) {
        item.setId(null);
        return repository.save(item);
    }

    // UPDATE
    public Airport update(Long id, Airport updated) {
        Airport existing = getById(id);
        existing.setAirportName(updated.getAirportName());
        existing.setCity(updated.getCity());
        existing.setIataCode(updated.getIataCode());
        existing.setTerminals(updated.getTerminals());
        existing.setRunways(updated.getRunways());
        return repository.save(existing);
    }

    // DELETE
    public void delete(Long id) {
        repository.delete(getById(id));
    }
}
