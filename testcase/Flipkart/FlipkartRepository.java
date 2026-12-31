package com.example.MsLab_Demo.repository;

import com.example.MsLab_Demo.model.Flipkart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FlipkartRepository extends JpaRepository<Flipkart, Long> {
}
