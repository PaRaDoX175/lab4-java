package org.example.lab4.entities;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "studentProfiles")
public class StudentProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Getter
    @Setter
    private String address;

    @Getter
    @Setter
    private String phone;

    @Getter
    @Setter
    private LocalDate birthDate;

    @OneToOne
    @JoinColumn(name = "studentId", nullable = false, unique = true)
    @JsonBackReference
    @Getter
    @Setter
    private Student student;

    public StudentProfile() {}

    public StudentProfile(String address, String phone, LocalDate birthDate) {
        this.address = address;
        this.phone = phone;
        this.birthDate = birthDate;
    }
}
