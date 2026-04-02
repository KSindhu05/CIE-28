package com.example.ia.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

@Entity
@Table(name = "course_outcomes")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class CourseOutcome {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "subjectId", nullable = false)
    private Subject subject;

    @Column(nullable = false)
    private String cieType; // e.g., CIE1, CIE2

    @Column(nullable = false)
    private String name; // e.g., CO-1, CO-2

    @Column(nullable = false)
    private Double maxMarks;

    private Double targetMarks;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Subject getSubject() { return subject; }
    public void setSubject(Subject subject) { this.subject = subject; }

    public String getCieType() { return cieType; }
    public void setCieType(String cieType) { this.cieType = cieType; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Double getMaxMarks() { return maxMarks; }
    public void setMaxMarks(Double maxMarks) { this.maxMarks = maxMarks; }

    public Double getTargetMarks() { return targetMarks; }
    public void setTargetMarks(Double targetMarks) { this.targetMarks = targetMarks; }
    
    public Long getSubjectId() {
        return subject != null ? subject.getId() : null;
    }
}
