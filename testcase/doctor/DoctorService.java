package com.example.MsLab_Demo.doctor;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class DoctorService {

    private final DoctorRepository repository;

    public DoctorService(DoctorRepository repository) {
        this.repository = repository;
    }

    public Doctor create(Doctor doctor) {
        return repository.save(doctor);
    }

    public List<Doctor> getAll() {
        return repository.findAll();
    }

    public Doctor getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Doctor not found with id " + id));
    }

    public Doctor update(Long id, Doctor updated) {
        Doctor existing = getById(id);
        existing.setName(updated.getName());
        existing.setSpecialization(updated.getSpecialization());
        existing.setQualification(updated.getQualification());
        existing.setExperienceYears(updated.getExperienceYears());
        existing.setPhone(updated.getPhone());
        existing.setEmail(updated.getEmail());
        return repository.save(existing);
    }

    public void delete(Long id) {
        Doctor existing = getById(id);
        repository.delete(existing);
    }
}
