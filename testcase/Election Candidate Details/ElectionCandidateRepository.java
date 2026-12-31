package com.example.MsLab_Demo.repository;

import com.example.MsLab_Demo.model.ElectionCandidate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ElectionCandidateRepository extends JpaRepository<ElectionCandidate, Long> {
}
