package com.example.MsLab_Demo.service;

import com.example.MsLab_Demo.model.AirTicket;
import com.example.MsLab_Demo.repository.AirTicketRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class AirTicketService {

    private final AirTicketRepository repository;

    public AirTicketService(AirTicketRepository repository) {
        this.repository = repository;
    }

    // READ ALL
    public List<AirTicket> getAll() {
        return repository.findAll();
    }

    // READ ONE
    public AirTicket getById(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "AirTicket not found with id " + id));
    }

    // CREATE
    public AirTicket create(AirTicket item) {
        item.setId(null);
        return repository.save(item);
    }

    // UPDATE
    public AirTicket update(Long id, AirTicket updated) {
        AirTicket existing = getById(id);
        existing.setPassengerName(updated.getPassengerName());
        existing.setFlightNumber(updated.getFlightNumber());
        existing.setSourceCity(updated.getSourceCity());
        existing.setDestinationCity(updated.getDestinationCity());
        existing.setFare(updated.getFare());
        return repository.save(existing);
    }

    // DELETE
    public void delete(Long id) {
        repository.delete(getById(id));
    }
}
