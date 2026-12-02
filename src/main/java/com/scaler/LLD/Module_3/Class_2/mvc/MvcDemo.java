package com.scaler.LLD.Module_3.Class_2.mvc;

import java.util.ArrayList;
import java.util.List;

/**
 * Sort a list of numbers and store it -- first as one method, then as layers:
 *   Client -> Controller -> Service -> Repository -> DB
 * Each layer has one job, so each can change (or be tested) on its own.
 */
public class MvcDemo {
    public static void main(String[] args) {
        System.out.println("=== 1. Brute force: one method sorts AND stores ===");
        BruteForceNumbers bruteForce = new BruteForceNumbers();
        System.out.println("  sortAndSave([5, 3, 9, 1]) -> row " + bruteForce.sortAndSave(List.of(5, 3, 9, 1))
                + "; to test the sort you need the table too, and to change storage you edit the sort");

        System.out.println("\n=== 2. Layers: watch the call go down and the result come back up ===");
        InMemoryNumbersRepository repository = new InMemoryNumbersRepository();
        NumbersController controller = new NumbersController(new NumbersService(repository));
        String response = controller.saveNumbers(List.of(5, 3, 9, 1));
        System.out.println("  client got: " + response + "; stored row: " + repository.findById(1));

        System.out.println("\n=== 3. Bad input stops at the controller -- the service is never called ===");
        controller.saveNumbers(List.of());

        System.out.println("\n=== 4. Test the business logic without a database ===");
        List<List<Integer>> saved = new ArrayList<>();
        NumbersRepository fake = new NumbersRepository() {
            @Override
            public int save(List<Integer> numbers) {
                saved.add(numbers);
                return 42;
            }

            @Override
            public List<Integer> findById(int id) {
                return saved.get(0);
            }
        };
        int id = new NumbersService(fake).sortAndSave(List.of(3, 1, 2));
        System.out.println("  fake repository received " + saved.get(0) + " (sorted: "
                + saved.get(0).equals(List.of(1, 2, 3)) + "), id " + id);
    }
}
