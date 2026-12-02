package com.scaler.LLD.Module_3.Class_2.mvc;

import java.util.ArrayList;
import java.util.List;

/** Service layer: the business logic (sorting). It doesn't know how or where the result is stored. */
public class NumbersService {
    private final NumbersRepository repository;

    public NumbersService(NumbersRepository repository) {
        this.repository = repository;
    }

    public int sortAndSave(List<Integer> numbers) {
        CallTrace.enter("NumbersService.sortAndSave(" + numbers + ")   [business logic: sort]");
        List<Integer> sorted = new ArrayList<>(numbers);
        sorted.sort(null);
        return CallTrace.exit(repository.save(sorted));
    }
}
