package org.example.controller;

import org.example.entity.StudentProfile;
import org.example.repository.StudentProfileRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/students/{id}/profile")
public class ProfileController {

    private final StudentProfileRepository repository;

    public ProfileController(StudentProfileRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<StudentProfile> getProfile(@PathVariable Long id) {
        Optional<StudentProfile> profile = repository.findByStudentId(id);
        return profile.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<StudentProfile> updateProfile(@PathVariable Long id, @RequestBody StudentProfile updatedProfile) {
        Optional<StudentProfile> existing = repository.findByStudentId(id);
        if (existing.isPresent()) {
            StudentProfile profile = existing.get();
            profile.setInterestsJson(updatedProfile.getInterestsJson());
            profile.setSkillsJson(updatedProfile.getSkillsJson());
            return ResponseEntity.ok(repository.save(profile));
        }
        return ResponseEntity.notFound().build();
    }
}