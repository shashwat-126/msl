package com.example.MsLab_Demo.service;

import com.example.MsLab_Demo.model.Hotel;
import com.example.MsLab_Demo.repository.HotelRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class HotelService {

    private final HotelRepository repository;

    public HotelService(HotelRepository repository) {
        this.repository = repository;
    }

    // READ ALL
    public List<Hotel> getAll() {
        return repository.findAll();
    }

    // READ ONE
    public Hotel getById(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Hotel not found with id " + id));
    }

    // CREATE
    public Hotel create(Hotel item) {
        item.setId(null);
        return repository.save(item);
    }

    // UPDATE
    public Hotel update(Long id, Hotel updated) {
        Hotel existing = getById(id);
        existing.setHotelName(updated.getHotelName());
        existing.setCity(updated.getCity());
        existing.setRating(updated.getRating());
        existing.setRoomCount(updated.getRoomCount());
        existing.setPricePerNight(updated.getPricePerNight());
        return repository.save(existing);
    }

    // DELETE
    public void delete(Long id) {
        repository.delete(getById(id));
    }
}
