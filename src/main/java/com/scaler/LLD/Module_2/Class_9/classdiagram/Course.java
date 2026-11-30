package com.scaler.LLD.Module_2.Class_9.classdiagram;

import java.util.ArrayList;
import java.util.List;

/**
 * Abstract class that realizes Payable. In a UML diagram its name is written in italics
 * (or marked {abstract}), and the dashed realization arrow goes FROM Course TO Payable.
 *
 * totalCourseCount counts every course ever created, so it's static -- static members are
 * underlined in UML.
 */
public abstract class Course implements Payable {
    private static int totalCourseCount;

    private final String title;
    private CourseStatus status;
    private final List<Student> students = new ArrayList<>();

    protected Course(String title) {
        this.title = title;
        this.status = CourseStatus.DRAFT;
        totalCourseCount++;
    }

    public void enroll(Student student) {
        if (status != CourseStatus.PUBLISHED) {
            throw new IllegalStateException(title + " is " + status + ", enrolment is closed");
        }
        students.add(student);
    }

    public void play() {
        System.out.println("  Playing " + title);
    }

    /** Payable: the price check stands in for a real payment call. */
    @Override
    public boolean pay(double amount) {
        return amount > 0;
    }

    public void publish() {
        status = CourseStatus.PUBLISHED;
    }

    public String getTitle() {
        return title;
    }

    public CourseStatus getStatus() {
        return status;
    }

    public int studentCount() {
        return students.size();
    }

    public static int getTotalCourseCount() {
        return totalCourseCount;
    }
}
