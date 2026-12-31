package com.example.MsLab_Demo.trainreservation;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class TrainReservationService {

    private final TrainReservationRepository repository;

    public TrainReservationService(TrainReservationRepository repository) {
        this.repository = repository;
    }

    public TrainReservation create(TrainReservation trainReservation) {
        return repository.save(trainReservation);
    }

    public List<TrainReservation> getAll() {
        return repository.findAll();
    }

    public TrainReservation getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("TrainReservation not found with id " + id));
    }

    public TrainReservation update(Long id, TrainReservation updated) {
        TrainReservation existing = getById(id);
        existing.setPassengerName(updated.getPassengerName());
        existing.setTrainNumber(updated.getTrainNumber());
        existing.setTrainName(updated.getTrainName());
        existing.setSource(updated.getSource());
        existing.setDestination(updated.getDestination());
        existing.setJourneyDate(updated.getJourneyDate());
        existing.setSeatNumber(updated.getSeatNumber());
        existing.setFare(updated.getFare());
        existing.setStatus(updated.getStatus());
        return repository.save(existing);
    }

    public void delete(Long id) {
        TrainReservation existing = getById(id);
        repository.delete(existing);
    }
}
