package com.example.MsLab_Demo.service;

import com.example.MsLab_Demo.model.Bank;
import com.example.MsLab_Demo.repository.BankRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class BankService {

    private final BankRepository repository;

    public BankService(BankRepository repository) {
        this.repository = repository;
    }

    // READ ALL
    public List<Bank> getAll() {
        return repository.findAll();
    }

    // READ ONE
    public Bank getById(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Bank not found with id " + id));
    }

    // CREATE
    public Bank create(Bank item) {
        item.setId(null);
        return repository.save(item);
    }

    // UPDATE
    public Bank update(Long id, Bank updated) {
        Bank existing = getById(id);
        existing.setBankName(updated.getBankName());
        existing.setBranch(updated.getBranch());
        existing.setIfscCode(updated.getIfscCode());
        existing.setCity(updated.getCity());
        return repository.save(existing);
    }

    // DELETE
    public void delete(Long id) {
        repository.delete(getById(id));
    }
}
