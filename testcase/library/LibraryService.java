package com.example.MsLab_Demo.library;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class LibraryService {

    private final LibraryRepository repository;

    public LibraryService(LibraryRepository repository) {
        this.repository = repository;
    }

    public Library create(Library library) {
        return repository.save(library);
    }

    public List<Library> getAll() {
        return repository.findAll();
    }

    public Library getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Library not found with id " + id));
    }

    public Library update(Long id, Library updated) {
        Library existing = getById(id);
        existing.setBookTitle(updated.getBookTitle());
        existing.setAuthor(updated.getAuthor());
        existing.setIsbn(updated.getIsbn());
        existing.setCategory(updated.getCategory());
        existing.setCopiesAvailable(updated.getCopiesAvailable());
        return repository.save(existing);
    }

    public void delete(Long id) {
        Library existing = getById(id);
        repository.delete(existing);
    }
}
