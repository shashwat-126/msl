package com.example.MsLab_Demo.service;

import com.example.MsLab_Demo.model.Accident;
import com.example.MsLab_Demo.repository.AccidentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class AccidentService {

    private final AccidentRepository repository;

    public AccidentService(AccidentRepository repository) {
        this.repository = repository;
    }

    // READ ALL
    public List<Accident> getAll() {
        return repository.findAll();
    }

    // READ ONE
    public Accident getById(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Accident not found with id " + id));
    }

    // CREATE
    public Accident create(Accident item) {
        item.setId(null);
        return repository.save(item);
    }

    // UPDATE
    public Accident update(Long id, Accident updated) {
        Accident existing = getById(id);
        existing.setLocation(updated.getLocation());
        existing.setAccidentDate(updated.getAccidentDate());
        existing.setSeverity(updated.getSeverity());
        existing.setVehiclesInvolved(updated.getVehiclesInvolved());
        return repository.save(existing);
    }

    // DELETE
    public void delete(Long id) {
        repository.delete(getById(id));
    }
}
