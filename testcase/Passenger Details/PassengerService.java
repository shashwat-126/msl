package com.example.MsLab_Demo.service;

import com.example.MsLab_Demo.model.Passenger;
import com.example.MsLab_Demo.repository.PassengerRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class PassengerService {

    private final PassengerRepository repository;

    public PassengerService(PassengerRepository repository) {
        this.repository = repository;
    }

    // READ ALL
    public List<Passenger> getAll() {
        return repository.findAll();
    }

    // READ ONE
    public Passenger getById(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Passenger not found with id " + id));
    }

    // CREATE
    public Passenger create(Passenger item) {
        item.setId(null);
        return repository.save(item);
    }

    // UPDATE
    public Passenger update(Long id, Passenger updated) {
        Passenger existing = getById(id);
        existing.setPassengerName(updated.getPassengerName());
        existing.setAge(updated.getAge());
        existing.setGender(updated.getGender());
        existing.setPhone(updated.getPhone());
        existing.setAddress(updated.getAddress());
        return repository.save(existing);
    }

    // DELETE
    public void delete(Long id) {
        repository.delete(getById(id));
    }
}
