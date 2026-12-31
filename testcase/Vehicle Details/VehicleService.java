package com.example.MsLab_Demo.service;

import com.example.MsLab_Demo.model.Vehicle;
import com.example.MsLab_Demo.repository.VehicleRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class VehicleService {

    private final VehicleRepository repository;

    public VehicleService(VehicleRepository repository) {
        this.repository = repository;
    }

    // READ ALL
    public List<Vehicle> getAll() {
        return repository.findAll();
    }

    // READ ONE
    public Vehicle getById(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Vehicle not found with id " + id));
    }

    // CREATE
    public Vehicle create(Vehicle item) {
        item.setId(null);
        return repository.save(item);
    }

    // UPDATE
    public Vehicle update(Long id, Vehicle updated) {
        Vehicle existing = getById(id);
        existing.setRegistrationNumber(updated.getRegistrationNumber());
        existing.setOwner(updated.getOwner());
        existing.setModel(updated.getModel());
        existing.setVehicleType(updated.getVehicleType());
        existing.setManufactureYear(updated.getManufactureYear());
        return repository.save(existing);
    }

    // DELETE
    public void delete(Long id) {
        repository.delete(getById(id));
    }
}
