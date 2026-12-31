package com.example.MsLab_Demo.stationerystock;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class StationeryStockService {

    private final StationeryStockRepository repository;

    public StationeryStockService(StationeryStockRepository repository) {
        this.repository = repository;
    }

    public StationeryStock create(StationeryStock stationeryStock) {
        return repository.save(stationeryStock);
    }

    public List<StationeryStock> getAll() {
        return repository.findAll();
    }

    public StationeryStock getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("StationeryStock not found with id " + id));
    }

    public StationeryStock update(Long id, StationeryStock updated) {
        StationeryStock existing = getById(id);
        existing.setItemName(updated.getItemName());
        existing.setCategory(updated.getCategory());
        existing.setQuantity(updated.getQuantity());
        existing.setUnitPrice(updated.getUnitPrice());
        existing.setSupplier(updated.getSupplier());
        return repository.save(existing);
    }

    public void delete(Long id) {
        StationeryStock existing = getById(id);
        repository.delete(existing);
    }
}
