package com.example.MsLab_Demo.service;

import com.example.MsLab_Demo.model.TravelCompany;
import com.example.MsLab_Demo.repository.TravelCompanyRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class TravelCompanyService {

    private final TravelCompanyRepository repository;

    public TravelCompanyService(TravelCompanyRepository repository) {
        this.repository = repository;
    }

    // READ ALL
    public List<TravelCompany> getAll() {
        return repository.findAll();
    }

    // READ ONE
    public TravelCompany getById(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "TravelCompany not found with id " + id));
    }

    // CREATE
    public TravelCompany create(TravelCompany item) {
        item.setId(null);
        return repository.save(item);
    }

    // UPDATE
    public TravelCompany update(Long id, TravelCompany updated) {
        TravelCompany existing = getById(id);
        existing.setCompanyName(updated.getCompanyName());
        existing.setCity(updated.getCity());
        existing.setPackageName(updated.getPackageName());
        existing.setPackagePrice(updated.getPackagePrice());
        existing.setPhone(updated.getPhone());
        return repository.save(existing);
    }

    // DELETE
    public void delete(Long id) {
        repository.delete(getById(id));
    }
}
