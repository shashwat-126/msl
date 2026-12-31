package com.example.MsLab_Demo.trainreservation;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/api/train-reservations")
public class TrainReservationController {

    private final TrainReservationService service;

    public TrainReservationController(TrainReservationService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TrainReservation create(@RequestBody TrainReservation trainReservation) {
        return service.create(trainReservation);
    }

    @GetMapping
    public List<TrainReservation> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public TrainReservation getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public TrainReservation update(@PathVariable Long id, @RequestBody TrainReservation trainReservation) {
        return service.update(id, trainReservation);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @ExceptionHandler(NoSuchElementException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String handleNotFound(NoSuchElementException ex) {
        return ex.getMessage();
    }
}
