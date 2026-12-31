package com.example.MsLab_Demo.repository;

import com.example.MsLab_Demo.model.ResearchScholar;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ResearchScholarRepository extends JpaRepository<ResearchScholar, Long> {
}
