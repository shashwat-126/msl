package com.example.MsLab_Demo.repository;

import com.example.MsLab_Demo.model.Olx;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OlxRepository extends JpaRepository<Olx, Long> {
}
