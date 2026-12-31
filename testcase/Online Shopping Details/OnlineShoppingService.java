package com.example.MsLab_Demo.service;

import com.example.MsLab_Demo.model.OnlineShopping;
import com.example.MsLab_Demo.repository.OnlineShoppingRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class OnlineShoppingService {

    private final OnlineShoppingRepository repository;

    public OnlineShoppingService(OnlineShoppingRepository repository) {
        this.repository = repository;
    }

    // READ ALL
    public List<OnlineShopping> getAll() {
        return repository.findAll();
    }

    // READ ONE
    public OnlineShopping getById(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "OnlineShopping not found with id " + id));
    }

    // CREATE
    public OnlineShopping create(OnlineShopping item) {
        item.setId(null);
        return repository.save(item);
    }

    // UPDATE
    public OnlineShopping update(Long id, OnlineShopping updated) {
        OnlineShopping existing = getById(id);
        existing.setCustomerName(updated.getCustomerName());
        existing.setProductName(updated.getProductName());
        existing.setQuantity(updated.getQuantity());
        existing.setTotalAmount(updated.getTotalAmount());
        existing.setOrderDate(updated.getOrderDate());
        return repository.save(existing);
    }

    // DELETE
    public void delete(Long id) {
        repository.delete(getById(id));
    }
}
