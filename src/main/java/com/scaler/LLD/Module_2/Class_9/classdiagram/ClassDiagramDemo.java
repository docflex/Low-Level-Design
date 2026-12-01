package com.scaler.LLD.Module_2.Class_9.classdiagram;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

/**
 * The Course class diagram from class, as running code:
 *
 *                <<interface>> Payable
 *                         △
 *                         ┆  realization (implements)
 *                  Course {abstract} ───status──> <<enumeration>> CourseStatus
 *                         △
 *              ┌──────────┴──────────┐  generalization (extends)
 *          LiveCourse          RecordedCourse
 */
public class ClassDiagramDemo {
    public static void main(String[] args) {
        LiveCourse lld = new LiveCourse("LLD Live", LocalDateTime.of(2026, 12, 1, 21, 0));
        RecordedCourse sql = new RecordedCourse("SQL Basics", 90);

        System.out.println("=== IS-A relationships from the diagram ===");
        System.out.println("  LiveCourse is a Course? " + (lld instanceof Course));
        System.out.println("  RecordedCourse is Payable? " + (sql instanceof Payable) + "  (inherited from Course)");
        System.out.println("  new Course(...)? doesn't compile -- Course is abstract");

        System.out.println("\n=== Enrolment (Student * ---- * Course) ===");
        Student rehber = new Student("Rehber");
        Student aman = new Student("Aman");
        try {
            rehber.enroll(lld);
        } catch (IllegalStateException e) {
            System.out.println("  " + e.getMessage());
        }
        lld.publish();
        sql.publish();
        rehber.enroll(lld);
        rehber.enroll(sql);
        aman.enroll(lld);
        System.out.println("  Rehber's courses: " + rehber.getCourses().stream().map(Course::getTitle).collect(Collectors.toList()));
        System.out.println("  students in " + lld.getTitle() + ": " + lld.studentCount());

        System.out.println("\n=== Subclass-specific behaviour ===");
        lld.startLive();
        sql.playRecording();
        sql.play();

        System.out.println("\n=== Static attribute (underlined in UML) ===");
        System.out.println("  totalCourseCount = " + Course.getTotalCourseCount());
    }
}
