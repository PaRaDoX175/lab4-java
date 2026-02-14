package org.example.lab4.entities;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "students")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Getter
    private Long id;

    @Getter
    @Setter
    private String first_name;

    @Getter
    @Setter
    private String last_name;

    @Column(name = "email", unique = true)
    @Getter
    @Setter
    private String email;

    @Getter
    @Setter
    private int age;

    @Getter
    @Setter
    @OneToOne(mappedBy = "student", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    public StudentProfile studentProfile;

    @Getter
    @Setter
    @ManyToMany
    @JoinTable(
            name = "student_courses",
            joinColumns = @JoinColumn(name = "studentId"),
            inverseJoinColumns = @JoinColumn(name = "courseId")
    )
    @JsonIgnore
    private List<Course> courses = new ArrayList<>();

    public Student() {
    }

    public Student(String firstName, String last_name, String email, int age) {
        this.first_name = firstName;
        this.last_name = last_name;
        this.email = email;
        this.age = age;
    }

    public void addCourse(Course course) {
        courses.add(course);
    }
}
