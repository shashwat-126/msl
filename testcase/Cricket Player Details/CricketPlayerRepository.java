package com.example.MsLab_Demo.repository;

import com.example.MsLab_Demo.model.CricketPlayer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CricketPlayerRepository extends JpaRepository<CricketPlayer, Long> {
}
