package com.example.MsLab_Demo.service;

import com.example.MsLab_Demo.model.TouristSpot;
import com.example.MsLab_Demo.repository.TouristSpotRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class TouristSpotService {

    private final TouristSpotRepository repository;

    public TouristSpotService(TouristSpotRepository repository) {
        this.repository = repository;
    }

    // READ ALL
    public List<TouristSpot> getAll() {
        return repository.findAll();
    }

    // READ ONE
    public TouristSpot getById(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "TouristSpot not found with id " + id));
    }

    // CREATE
    public TouristSpot create(TouristSpot item) {
        item.setId(null);
        return repository.save(item);
    }

    // UPDATE
    public TouristSpot update(Long id, TouristSpot updated) {
        TouristSpot existing = getById(id);
        existing.setSpotName(updated.getSpotName());
        existing.setDistrict(updated.getDistrict());
        existing.setState(updated.getState());
        existing.setTicketPrice(updated.getTicketPrice());
        existing.setOpeningHours(updated.getOpeningHours());
        return repository.save(existing);
    }

    // DELETE
    public void delete(Long id) {
        repository.delete(getById(id));
    }
}
