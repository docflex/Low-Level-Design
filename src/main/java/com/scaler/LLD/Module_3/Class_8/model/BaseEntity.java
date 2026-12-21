package com.scaler.LLD.Module_3.Class_8.model;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * What every entity (every table) has: an id and audit columns. Ids are numbered per entity type,
 * starting at 1 -- like an AUTO_INCREMENT column, where each table numbers its own rows.
 */
public abstract class BaseEntity {
    private static final Map<Class<?>, AtomicInteger> NEXT_ID = new ConcurrentHashMap<>();

    private final int id;
    private final LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    protected BaseEntity() {
        this.id = NEXT_ID.computeIfAbsent(getClass(), type -> new AtomicInteger()).incrementAndGet();
        this.createdAt = LocalDateTime.now();
        this.updatedAt = createdAt;
    }

    public int getId() {
        return id;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    protected void touch() {
        this.updatedAt = LocalDateTime.now();
    }
}
