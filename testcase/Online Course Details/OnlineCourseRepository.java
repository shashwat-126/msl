package com.example.MsLab_Demo.repository;

import com.example.MsLab_Demo.model.OnlineCourse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OnlineCourseRepository extends JpaRepository<OnlineCourse, Long> {
}
