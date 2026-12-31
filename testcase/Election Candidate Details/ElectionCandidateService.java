package com.example.MsLab_Demo.service;

import com.example.MsLab_Demo.model.ElectionCandidate;
import com.example.MsLab_Demo.repository.ElectionCandidateRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ElectionCandidateService {

    private final ElectionCandidateRepository repository;

    public ElectionCandidateService(ElectionCandidateRepository repository) {
        this.repository = repository;
    }

    // READ ALL
    public List<ElectionCandidate> getAll() {
        return repository.findAll();
    }

    // READ ONE
    public ElectionCandidate getById(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "ElectionCandidate not found with id " + id));
    }

    // CREATE
    public ElectionCandidate create(ElectionCandidate item) {
        item.setId(null);
        return repository.save(item);
    }

    // UPDATE
    public ElectionCandidate update(Long id, ElectionCandidate updated) {
        ElectionCandidate existing = getById(id);
        existing.setCandidateName(updated.getCandidateName());
        existing.setParty(updated.getParty());
        existing.setConstituency(updated.getConstituency());
        existing.setAge(updated.getAge());
        existing.setVotes(updated.getVotes());
        return repository.save(existing);
    }

    // DELETE
    public void delete(Long id) {
        repository.delete(getById(id));
    }
}
