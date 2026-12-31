package com.example.MsLab_Demo.service;

import com.example.MsLab_Demo.model.MakeMyTrip;
import com.example.MsLab_Demo.repository.MakeMyTripRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class MakeMyTripService {

    private final MakeMyTripRepository repository;

    public MakeMyTripService(MakeMyTripRepository repository) {
        this.repository = repository;
    }

    // READ ALL
    public List<MakeMyTrip> getAll() {
        return repository.findAll();
    }

    // READ ONE
    public MakeMyTrip getById(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "MakeMyTrip not found with id " + id));
    }

    // CREATE
    public MakeMyTrip create(MakeMyTrip item) {
        item.setId(null);
        return repository.save(item);
    }

    // UPDATE
    public MakeMyTrip update(Long id, MakeMyTrip updated) {
        MakeMyTrip existing = getById(id);
        existing.setCustomerName(updated.getCustomerName());
        existing.setBookingType(updated.getBookingType());
        existing.setDestination(updated.getDestination());
        existing.setBookingDate(updated.getBookingDate());
        existing.setAmount(updated.getAmount());
        return repository.save(existing);
    }

    // DELETE
    public void delete(Long id) {
        repository.delete(getById(id));
    }
}
