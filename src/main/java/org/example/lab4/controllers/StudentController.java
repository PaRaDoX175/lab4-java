package org.example.lab4.controllers;

import org.example.lab4.entities.Course;
import org.example.lab4.entities.Lesson;
import org.example.lab4.entities.Student;
import org.example.lab4.repositories.StudentRepository;
import org.example.lab4.services.MyService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {
    private final MyService service;

    public StudentController(MyService service) {
        this.service = service;
    }

    @PostMapping
    public Student createStudent(@RequestBody Student student) {
        return service.saveStudentWithProfile(student);
    }

    @PostMapping("/{studentId}/courses/{courseId}")
    public Student assign(@PathVariable Long studentId, @PathVariable Long courseId) {
        return service.assignStudentToCourse(studentId, courseId);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteStudent(id);
    }
}
