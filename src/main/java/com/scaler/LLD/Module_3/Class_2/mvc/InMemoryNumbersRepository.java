package com.scaler.LLD.Module_3.Class_2.mvc;

import java.util.ArrayList;
import java.util.List;

/** Stands in for the database: a list of rows. A real one would run an INSERT here. */
public class InMemoryNumbersRepository implements NumbersRepository {
    private final List<List<Integer>> table = new ArrayList<>();

    @Override
    public int save(List<Integer> numbers) {
        CallTrace.enter("InMemoryNumbersRepository.save(" + numbers + ")   [DB: INSERT]");
        table.add(List.copyOf(numbers));
        return CallTrace.exit(table.size());
    }

    @Override
    public List<Integer> findById(int id) {
        return table.get(id - 1);
    }
}
