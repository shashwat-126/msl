package com.example.MsLab_Demo.patient;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class PatientService {

    private final PatientRepository repository;

    public PatientService(PatientRepository repository) {
        this.repository = repository;
    }

    public Patient create(Patient patient) {
        return repository.save(patient);
    }

    public List<Patient> getAll() {
        return repository.findAll();
    }

    public Patient getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Patient not found with id " + id));
    }

    public Patient update(Long id, Patient updated) {
        Patient existing = getById(id);
        existing.setName(updated.getName());
        existing.setAge(updated.getAge());
        existing.setGender(updated.getGender());
        existing.setPhone(updated.getPhone());
        existing.setDiagnosis(updated.getDiagnosis());
        existing.setAdmissionDate(updated.getAdmissionDate());
        return repository.save(existing);
    }

    public void delete(Long id) {
        Patient existing = getById(id);
        repository.delete(existing);
    }
}
