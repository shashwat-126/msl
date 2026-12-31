package com.example.MsLab_Demo.repository;

import com.example.MsLab_Demo.model.MakeMyTrip;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MakeMyTripRepository extends JpaRepository<MakeMyTrip, Long> {
}
