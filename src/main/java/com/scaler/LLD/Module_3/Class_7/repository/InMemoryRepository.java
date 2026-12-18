package com.scaler.LLD.Module_3.Class_7.repository;

import com.scaler.LLD.Module_3.Class_7.model.BaseEntity;

import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * The two operations every table needs -- save and get -- written once for any entity type.
 * <T extends BaseEntity> is the upper bound: only entities (BaseEntity and its children) are accepted.
 *
 * Rows are kept in a map keyed by id, NOT in a list indexed by id: with a list, items.set(id, item)
 * treats the id as a position, which breaks as soon as ids start at 1, a row is removed, or an id was
 * set somewhere else. Every method is synchronized, so two gates can save at the same moment without
 * losing rows or handing out the same id twice.
 */
public class InMemoryRepository<T extends BaseEntity> {

    private final Map<Integer, T> items = new LinkedHashMap<>();
    private int lastId = 0;

    public synchronized T save(T item) {
        if (item.getId() == null) {
            item.setId(++lastId);
            item.setCreatedAt(new Date());
        } else {
            lastId = Math.max(lastId, item.getId());
            item.setUpdatedAt(new Date());
        }
        items.put(item.getId(), item);
        return item;
    }

    public synchronized Optional<T> findById(Integer id) {
        return Optional.ofNullable(items.get(id));
    }

    public synchronized List<T> findAll() {
        return new ArrayList<>(items.values());
    }
}
