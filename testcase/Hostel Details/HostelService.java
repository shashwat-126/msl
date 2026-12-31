package com.example.MsLab_Demo.service;

import com.example.MsLab_Demo.model.Hostel;
import com.example.MsLab_Demo.repository.HostelRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class HostelService {

    private final HostelRepository repository;

    public HostelService(HostelRepository repository) {
        this.repository = repository;
    }

    // READ ALL
    public List<Hostel> getAll() {
        return repository.findAll();
    }

    // READ ONE
    public Hostel getById(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Hostel not found with id " + id));
    }

    // CREATE
    public Hostel create(Hostel item) {
        item.setId(null);
        return repository.save(item);
    }

    // UPDATE
    public Hostel update(Long id, Hostel updated) {
        Hostel existing = getById(id);
        existing.setHostelName(updated.getHostelName());
        existing.setWardenName(updated.getWardenName());
        existing.setTotalRooms(updated.getTotalRooms());
        existing.setCity(updated.getCity());
        return repository.save(existing);
    }

    // DELETE
    public void delete(Long id) {
        repository.delete(getById(id));
    }
}
