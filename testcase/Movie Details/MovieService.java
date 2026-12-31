package com.example.MsLab_Demo.service;

import com.example.MsLab_Demo.model.Movie;
import com.example.MsLab_Demo.repository.MovieRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class MovieService {

    private final MovieRepository repository;

    public MovieService(MovieRepository repository) {
        this.repository = repository;
    }

    // READ ALL
    public List<Movie> getAll() {
        return repository.findAll();
    }

    // READ ONE
    public Movie getById(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Movie not found with id " + id));
    }

    // CREATE
    public Movie create(Movie item) {
        item.setId(null);
        return repository.save(item);
    }

    // UPDATE
    public Movie update(Long id, Movie updated) {
        Movie existing = getById(id);
        existing.setMovieTitle(updated.getMovieTitle());
        existing.setDirector(updated.getDirector());
        existing.setLanguage(updated.getLanguage());
        existing.setReleaseDate(updated.getReleaseDate());
        existing.setRating(updated.getRating());
        return repository.save(existing);
    }

    // DELETE
    public void delete(Long id) {
        repository.delete(getById(id));
    }
}
