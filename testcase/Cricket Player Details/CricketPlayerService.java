package com.example.MsLab_Demo.service;

import com.example.MsLab_Demo.model.CricketPlayer;
import com.example.MsLab_Demo.repository.CricketPlayerRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class CricketPlayerService {

    private final CricketPlayerRepository repository;

    public CricketPlayerService(CricketPlayerRepository repository) {
        this.repository = repository;
    }

    // READ ALL
    public List<CricketPlayer> getAll() {
        return repository.findAll();
    }

    // READ ONE
    public CricketPlayer getById(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "CricketPlayer not found with id " + id));
    }

    // CREATE
    public CricketPlayer create(CricketPlayer item) {
        item.setId(null);
        return repository.save(item);
    }

    // UPDATE
    public CricketPlayer update(Long id, CricketPlayer updated) {
        CricketPlayer existing = getById(id);
        existing.setName(updated.getName());
        existing.setTeam(updated.getTeam());
        existing.setPlayerRole(updated.getPlayerRole());
        existing.setTotalRuns(updated.getTotalRuns());
        return repository.save(existing);
    }

    // DELETE
    public void delete(Long id) {
        repository.delete(getById(id));
    }
}
