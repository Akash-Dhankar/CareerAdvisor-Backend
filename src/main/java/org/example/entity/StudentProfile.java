package org.example.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.Instant;

@Entity
@Table(name = "profiles")
@Data
public class StudentProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "student_id", nullable = false)
    private Long studentId;

    @Column(columnDefinition = "jsonb")
    private String interestsJson;

    @Column(columnDefinition = "jsonb")
    private String skillsJson;

    private Instant createdAt = Instant.now();
}