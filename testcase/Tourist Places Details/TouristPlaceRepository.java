package com.example.MsLab_Demo.repository;

import com.example.MsLab_Demo.model.TouristPlace;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TouristPlaceRepository extends JpaRepository<TouristPlace, Long> {
}
