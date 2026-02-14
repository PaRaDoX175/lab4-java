package org.example.lab4.services;

import org.example.lab4.entities.Course;
import org.example.lab4.entities.Lesson;
import org.example.lab4.entities.Student;
import org.example.lab4.repositories.CourseRepository;
import org.example.lab4.repositories.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class MyService {
    private final StudentRepository studentRepo;
    private final CourseRepository courseRepo;

    public MyService(StudentRepository studentRepo, CourseRepository courseRepo) {
        this.studentRepo = studentRepo;
        this.courseRepo = courseRepo;
    }

    @Transactional
    public Student saveStudentWithProfile(Student student) {
        if (student.getStudentProfile() != null) {
            student.getStudentProfile().setStudent(student);
        }
        return studentRepo.save(student);
    }

    @Transactional
    public Student assignStudentToCourse(Long studentId, Long courseId) {
        Student s = studentRepo.findById(studentId).orElseThrow();
        Course c = courseRepo.findById(courseId).orElseThrow();

        s.addCourse(c);
        return studentRepo.save(s);
    }

    @Transactional
    public void deleteStudent(Long studentId) {
        Student s = studentRepo.findById(studentId).orElseThrow();

        studentRepo.delete(s);
    }
}
