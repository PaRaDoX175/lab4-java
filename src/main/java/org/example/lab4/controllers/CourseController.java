package org.example.lab4.controllers;

import org.example.lab4.entities.Course;
import org.example.lab4.entities.Lesson;
import org.example.lab4.services.CourseService;
import org.example.lab4.services.MyService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/course")
public class CourseController {
    private final CourseService service;

    public CourseController(CourseService service) {
        this.service = service;
    }

    @PostMapping("/{courseId}/lessons")
    public Course addLessons(@PathVariable Long courseId, @RequestBody List<Lesson> lessons) {
        return service.addLessonsToCourse(courseId, lessons);
    }

    @PostMapping("/add")
    public void addCourse(@RequestBody Course c) {
        service.addCourse(c);
    }

    @GetMapping("/{id}")
    public Course getCourseById(@PathVariable Long id) {
        return service.getCourseById(id);
    }
}
