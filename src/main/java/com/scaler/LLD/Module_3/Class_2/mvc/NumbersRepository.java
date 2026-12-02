package com.scaler.LLD.Module_3.Class_2.mvc;

import java.util.List;

/** Repository layer: the only place that knows how data is stored. */
public interface NumbersRepository {
    int save(List<Integer> numbers);

    List<Integer> findById(int id);
}
