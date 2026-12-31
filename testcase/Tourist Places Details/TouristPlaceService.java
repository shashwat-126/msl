package com.example.MsLab_Demo.service;

import com.example.MsLab_Demo.model.TouristPlace;
import com.example.MsLab_Demo.repository.TouristPlaceRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class TouristPlaceService {

    private final TouristPlaceRepository repository;

    public TouristPlaceService(TouristPlaceRepository repository) {
        this.repository = repository;
    }

    // READ ALL
    public List<TouristPlace> getAll() {
        return repository.findAll();
    }

    // READ ONE
    public TouristPlace getById(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "TouristPlace not found with id " + id));
    }

    // CREATE
    public TouristPlace create(TouristPlace item) {
        item.setId(null);
        return repository.save(item);
    }

    // UPDATE
    public TouristPlace update(Long id, TouristPlace updated) {
        TouristPlace existing = getById(id);
        existing.setPlaceName(updated.getPlaceName());
        existing.setState(updated.getState());
        existing.setCategory(updated.getCategory());
        existing.setEntryFee(updated.getEntryFee());
        existing.setBestSeason(updated.getBestSeason());
        return repository.save(existing);
    }

    // DELETE
    public void delete(Long id) {
        repository.delete(getById(id));
    }
}
