package com.example.MsLab_Demo.service;

import com.example.MsLab_Demo.model.InsurancePolicy;
import com.example.MsLab_Demo.repository.InsurancePolicyRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class InsurancePolicyService {

    private final InsurancePolicyRepository repository;

    public InsurancePolicyService(InsurancePolicyRepository repository) {
        this.repository = repository;
    }

    // READ ALL
    public List<InsurancePolicy> getAll() {
        return repository.findAll();
    }

    // READ ONE
    public InsurancePolicy getById(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "InsurancePolicy not found with id " + id));
    }

    // CREATE
    public InsurancePolicy create(InsurancePolicy item) {
        item.setId(null);
        return repository.save(item);
    }

    // UPDATE
    public InsurancePolicy update(Long id, InsurancePolicy updated) {
        InsurancePolicy existing = getById(id);
        existing.setPolicyNumber(updated.getPolicyNumber());
        existing.setHolderName(updated.getHolderName());
        existing.setPolicyType(updated.getPolicyType());
        existing.setPremium(updated.getPremium());
        existing.setExpiryDate(updated.getExpiryDate());
        return repository.save(existing);
    }

    // DELETE
    public void delete(Long id) {
        repository.delete(getById(id));
    }
}
