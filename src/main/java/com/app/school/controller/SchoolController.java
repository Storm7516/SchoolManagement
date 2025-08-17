package com.app.school.controller;

import com.app.school.model.School;
import com.app.school.repository.SchoolRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class SchoolController {
    private static final Logger log = LoggerFactory.getLogger(SchoolController.class);

    // Inject SchoolRepository
    @Autowired
    private SchoolRepository schoolRepository;

    // Create a new school
    @PostMapping("/schools")
    public School createSchool(@RequestBody School school) {
        return schoolRepository.save(school);
    }

    // Get all schools
    @GetMapping("/schools")
    public List<School> getAllSchools() {
        return schoolRepository.findAll();
    }

    // Get a school by id
    @GetMapping("/schools/{id}")
    public ResponseEntity<School> getSchoolById(@PathVariable Long id) {
        return schoolRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Update a school
    @PutMapping("/schools/{id}")
    public ResponseEntity<School> updateSchool(@PathVariable Long id, @RequestBody School schoolDetails) {
        return schoolRepository.findById(id)
                .map(school -> {
                    school.setName(schoolDetails.getName());
                    school.setAddress(schoolDetails.getAddress());
                    // set other fields as needed
                    return ResponseEntity.ok(schoolRepository.save(school));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // Delete a school
    @DeleteMapping("/schools/{id}")
    public ResponseEntity<Object> deleteSchool(@PathVariable Long id) {
        return schoolRepository.findById(id)
                .map(school -> {
                    schoolRepository.delete(school);
                    return ResponseEntity.noContent().build();
                }).orElse(ResponseEntity.notFound().build());
    }
}
