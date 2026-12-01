package com.scaler.LLD.Module_2.Class_9.classdiagram;

import java.util.ArrayList;
import java.util.List;

/**
 * UML (getters/setters left out, as usual):
 *   ┌────────────────────────────────┐
 *   │            Student             │
 *   ├────────────────────────────────┤
 *   │ - name: String                 │
 *   │ - courses: List<Course>        │
 *   ├────────────────────────────────┤
 *   │ + enroll(course: Course): void │
 *   └────────────────────────────────┘
 * Student * ──── * Course: many-to-many, stored in a student_course junction table.
 */
public class Student {
    private static final double ENROLMENT_FEE = 4999;

    private final String name;
    private final List<Course> courses = new ArrayList<>();

    public Student(String name) {
        this.name = name;
    }

    /** Enrolling always includes paying -- the <<include>> relationship from the use case diagram. */
    public void enroll(Course course) {
        if (!course.pay(ENROLMENT_FEE)) {
            throw new IllegalStateException("Payment failed");
        }
        course.enroll(this);
        courses.add(course);
    }

    public String getName() {
        return name;
    }

    public List<Course> getCourses() {
        return List.copyOf(courses);
    }
}
