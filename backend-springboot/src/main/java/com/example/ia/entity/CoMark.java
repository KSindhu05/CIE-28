package com.example.ia.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

@Entity
@Table(name = "co_marks")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class CoMark {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "studentId", nullable = false)
    private Student student;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "courseOutcomeId", nullable = false)
    private CourseOutcome courseOutcome;

    private Double score;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }

    public CourseOutcome getCourseOutcome() { return courseOutcome; }
    public void setCourseOutcome(CourseOutcome courseOutcome) { this.courseOutcome = courseOutcome; }

    public Double getScore() { return score; }
    public void setScore(Double score) { this.score = score; }

    public Long getStudentId() {
        return student != null ? student.getId() : null;
    }

    public Long getCourseOutcomeId() {
        return courseOutcome != null ? courseOutcome.getId() : null;
    }
}
