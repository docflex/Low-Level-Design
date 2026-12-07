package com.scaler.LLD.Module_3.Class_2.mvc;

import java.util.ArrayList;
import java.util.List;

/** The version from class before layering: one method validates nothing, sorts AND stores. */
public class BruteForceNumbers {
    private final List<List<Integer>> table = new ArrayList<>();

    public int sortAndSave(List<Integer> nums) {
        List<Integer> sorted = new ArrayList<>(nums);
        sorted.sort(null);            // business logic (null = natural order; List.sort() needs an argument)
        table.add(sorted);            // database logic, in the same method
        return table.size();
    }
}
