package com.example.ia.repository;

import com.example.ia.entity.CourseOutcome;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseOutcomeRepository extends JpaRepository<CourseOutcome, Long> {
    List<CourseOutcome> findBySubject_Id(Long subjectId);
    List<CourseOutcome> findBySubject_IdAndCieType(Long subjectId, String cieType);
}
