package com.example.ia.controller;

import com.example.ia.entity.CourseOutcome;
import com.example.ia.entity.Subject;
import com.example.ia.repository.CourseOutcomeRepository;
import com.example.ia.repository.SubjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/course-outcomes")
public class CourseOutcomeController {

    @Autowired
    private CourseOutcomeRepository courseOutcomeRepository;

    @Autowired
    private SubjectRepository subjectRepository;

    @GetMapping("/subject/{subjectId}")
    @PreAuthorize("hasRole('FACULTY') or hasRole('HOD') or hasRole('PRINCIPAL')")
    public ResponseEntity<?> getCourseOutcomesBySubject(@PathVariable Long subjectId) {
        List<CourseOutcome> cos = courseOutcomeRepository.findBySubject_Id(subjectId);
        return ResponseEntity.ok(cos);
    }

    @PostMapping("/subject/{subjectId}")
    @PreAuthorize("hasRole('FACULTY') or hasRole('HOD')")
    public ResponseEntity<?> addCourseOutcome(@PathVariable Long subjectId, @RequestBody CourseOutcome request) {
        Subject subject = subjectRepository.findById(subjectId).orElse(null);
        if (subject == null) {
            return ResponseEntity.badRequest().body(Map.of("message", "Subject not found"));
        }
        
        request.setSubject(subject);
        CourseOutcome saved = courseOutcomeRepository.save(request);
        return ResponseEntity.ok(saved);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('FACULTY') or hasRole('HOD')")
    public ResponseEntity<?> deleteCourseOutcome(@PathVariable Long id) {
        courseOutcomeRepository.deleteById(id);
        return ResponseEntity.ok(Map.of("message", "Course Outcome deleted"));
    }
}
