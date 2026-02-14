package org.example.lab4.entities;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "lessons")
public class Lesson {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Getter
    @Setter
    private String topic;

    @Getter
    @Setter
    private int duration;

    @Getter
    @Setter
    @ManyToOne
    @JoinColumn(name = "courseId", nullable = false)
    @JsonBackReference
    private Course course;

    public Lesson() {}

    public Lesson(String topic, int duration) {
        this.topic = topic;
        this.duration = duration;
    }
}
