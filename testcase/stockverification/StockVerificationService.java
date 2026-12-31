package com.example.MsLab_Demo.stockverification;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class StockVerificationService {

    private final StockVerificationRepository repository;

    public StockVerificationService(StockVerificationRepository repository) {
        this.repository = repository;
    }

    public StockVerification create(StockVerification stockVerification) {
        return repository.save(stockVerification);
    }

    public List<StockVerification> getAll() {
        return repository.findAll();
    }

    public StockVerification getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("StockVerification not found with id " + id));
    }

    public StockVerification update(Long id, StockVerification updated) {
        StockVerification existing = getById(id);
        existing.setItemName(updated.getItemName());
        existing.setSystemQuantity(updated.getSystemQuantity());
        existing.setPhysicalQuantity(updated.getPhysicalQuantity());
        existing.setVerifiedBy(updated.getVerifiedBy());
        existing.setVerificationDate(updated.getVerificationDate());
        existing.setRemarks(updated.getRemarks());
        return repository.save(existing);
    }

    public void delete(Long id) {
        StockVerification existing = getById(id);
        repository.delete(existing);
    }
}
