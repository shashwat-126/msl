package com.example.MsLab_Demo.service;

import com.example.MsLab_Demo.model.ResearchScholar;
import com.example.MsLab_Demo.repository.ResearchScholarRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ResearchScholarService {

    private final ResearchScholarRepository repository;

    public ResearchScholarService(ResearchScholarRepository repository) {
        this.repository = repository;
    }

    // READ ALL
    public List<ResearchScholar> getAll() {
        return repository.findAll();
    }

    // READ ONE
    public ResearchScholar getById(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "ResearchScholar not found with id " + id));
    }

    // CREATE
    public ResearchScholar create(ResearchScholar item) {
        item.setId(null);
        return repository.save(item);
    }

    // UPDATE
    public ResearchScholar update(Long id, ResearchScholar updated) {
        ResearchScholar existing = getById(id);
        existing.setScholarName(updated.getScholarName());
        existing.setDepartment(updated.getDepartment());
        existing.setGuide(updated.getGuide());
        existing.setResearchTopic(updated.getResearchTopic());
        existing.setJoiningYear(updated.getJoiningYear());
        return repository.save(existing);
    }

    // DELETE
    public void delete(Long id) {
        repository.delete(getById(id));
    }
}
