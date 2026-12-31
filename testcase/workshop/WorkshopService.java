package com.example.MsLab_Demo.workshop;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class WorkshopService {

    private final WorkshopRepository repository;

    public WorkshopService(WorkshopRepository repository) {
        this.repository = repository;
    }

    public Workshop create(Workshop workshop) {
        return repository.save(workshop);
    }

    public List<Workshop> getAll() {
        return repository.findAll();
    }

    public Workshop getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Workshop not found with id " + id));
    }

    public Workshop update(Long id, Workshop updated) {
        Workshop existing = getById(id);
        existing.setTitle(updated.getTitle());
        existing.setInstructor(updated.getInstructor());
        existing.setVenue(updated.getVenue());
        existing.setWorkshopDate(updated.getWorkshopDate());
        existing.setCapacity(updated.getCapacity());
        existing.setFee(updated.getFee());
        return repository.save(existing);
    }

    public void delete(Long id) {
        Workshop existing = getById(id);
        repository.delete(existing);
    }
}
