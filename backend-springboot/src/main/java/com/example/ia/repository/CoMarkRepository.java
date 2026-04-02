package com.example.ia.repository;

import com.example.ia.entity.CoMark;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CoMarkRepository extends JpaRepository<CoMark, Long> {
    List<CoMark> findByCourseOutcome_Subject_Id(Long subjectId);
    List<CoMark> findByStudent_IdAndCourseOutcome_Id(Long studentId, Long courseOutcomeId);
}
