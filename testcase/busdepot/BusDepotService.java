package com.example.MsLab_Demo.busdepot;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class BusDepotService {

    private final BusDepotRepository repository;

    public BusDepotService(BusDepotRepository repository) {
        this.repository = repository;
    }

    public BusDepot create(BusDepot busDepot) {
        return repository.save(busDepot);
    }

    public List<BusDepot> getAll() {
        return repository.findAll();
    }

    public BusDepot getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("BusDepot not found with id " + id));
    }

    public BusDepot update(Long id, BusDepot updated) {
        BusDepot existing = getById(id);
        existing.setDepotName(updated.getDepotName());
        existing.setLocation(updated.getLocation());
        existing.setTotalBuses(updated.getTotalBuses());
        existing.setManagerName(updated.getManagerName());
        existing.setContactNumber(updated.getContactNumber());
        return repository.save(existing);
    }

    public void delete(Long id) {
        BusDepot existing = getById(id);
        repository.delete(existing);
    }
}
