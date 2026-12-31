package com.example.MsLab_Demo.service;

import com.example.MsLab_Demo.model.Restaurant;
import com.example.MsLab_Demo.repository.RestaurantRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class RestaurantService {

    private final RestaurantRepository repository;

    public RestaurantService(RestaurantRepository repository) {
        this.repository = repository;
    }

    // READ ALL
    public List<Restaurant> getAll() {
        return repository.findAll();
    }

    // READ ONE
    public Restaurant getById(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Restaurant not found with id " + id));
    }

    // CREATE
    public Restaurant create(Restaurant item) {
        item.setId(null);
        return repository.save(item);
    }

    // UPDATE
    public Restaurant update(Long id, Restaurant updated) {
        Restaurant existing = getById(id);
        existing.setName(updated.getName());
        existing.setCuisine(updated.getCuisine());
        existing.setCity(updated.getCity());
        existing.setRating(updated.getRating());
        return repository.save(existing);
    }

    // DELETE
    public void delete(Long id) {
        repository.delete(getById(id));
    }
}
