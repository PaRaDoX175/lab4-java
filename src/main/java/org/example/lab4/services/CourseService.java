package org.example.lab4.services;

import org.example.lab4.entities.Course;
import org.example.lab4.entities.Lesson;
import org.example.lab4.repositories.CourseRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CourseService {
    private final CourseRepository repository;

    public CourseService(CourseRepository repository) {
        this.repository = repository;
    }

    public Course getCourseById(Long id) {
        return repository.findById(id).orElseThrow();
    }

    @Transactional
    public void addCourse(Course c) {
        repository.save(c);
    }

    @Transactional
    public Course addLessonsToCourse(Long courseId, List<Lesson> lessons) {
        Course c = repository.findById(courseId).orElseThrow();

        for (Lesson l : lessons) {
            c.addLesson(l);
        }

        return repository.save(c);
    }
}
