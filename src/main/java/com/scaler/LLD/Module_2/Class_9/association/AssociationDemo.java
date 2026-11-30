package com.scaler.LLD.Module_2.Class_9.association;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/**
 * Relationships between classes, in code:
 *  1. Inheritance (IS-A)           Dove ───▷ Bird
 *  2. Aggregation (weak HAS-A)     University ◇──── Student   -- students exist on their own
 *  3. Composition (strong HAS-A)   House ◆──── Room           -- rooms created and owned by the house
 *  4. "Created inside" isn't enough: a getter that leaks the part breaks composition
 */
public class AssociationDemo {

    static class Bird {
    }

    static class Dove extends Bird {
    }

    static class Student {
        final String name;

        Student(String name) {
            this.name = name;
        }
    }

    /** Aggregation: students are created elsewhere and passed in; the university just refers to them. */
    static class University {
        private final List<Student> students = new ArrayList<>();

        void admit(Student student) {
            students.add(student);
        }

        int size() {
            return students.size();
        }
    }

    static class Room {
        final String name;

        Room(String name) {
            this.name = name;
        }
    }

    /** Composition: the house creates its rooms and never hands them out. */
    static class House {
        private final List<Room> rooms = new ArrayList<>();

        House(String... roomNames) {
            for (String roomName : roomNames) {
                rooms.add(new Room(roomName));
            }
        }

        int roomCount() {
            return rooms.size();
        }
    }

    static class Engine {
        String start() {
            return "vroom";
        }
    }

    /** Looks like composition (engine created inside) -- but the getter lets the engine escape. */
    static class LeakyCar {
        private final Engine engine = new Engine();

        Engine getEngine() {
            return engine;
        }
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== 1. Inheritance: IS-A ===");
        Bird bird = new Dove();
        System.out.println("  a Dove is a Bird? " + (bird instanceof Bird));

        System.out.println("\n=== 2. Aggregation: the part lives on without the whole ===");
        Student riya = new Student("Riya");
        Student kunal = new Student("Kunal");
        University university = new University();
        university.admit(riya);
        university.admit(kunal);
        System.out.println("  university has " + university.size() + " students");
        university = null;   // the university closes down
        System.out.println("  university gone -- " + riya.name + " and " + kunal.name + " still exist and can join another one");

        System.out.println("\n=== 3. Composition: the part only exists inside the whole ===");
        House house = new House("Kitchen", "Bedroom");
        System.out.println("  house has " + house.roomCount() + " rooms; nobody outside holds a Room");
        System.out.println("  when the house is gone, its rooms are unreachable too -- they go with it");

        System.out.println("\n=== 4. A getter breaks composition ===");
        LeakyCar car = new LeakyCar();
        Engine escaped = car.getEngine();
        WeakReference<LeakyCar> carRef = new WeakReference<>(car);
        car = null;
        for (int i = 0; i < 5 && carRef.get() != null; i++) {
            System.gc();
            Thread.sleep(20);
        }
        System.out.println("  car garbage-collected: " + (carRef.get() == null)
                + "; engine still works: " + escaped.start());
        System.out.println("  composition is about ownership and lifetime, not just where 'new' is written");
    }
}
