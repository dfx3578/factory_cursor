package com.crmpro.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Minimal in-memory repository backed by a {@link ConcurrentHashMap}.
 * Ids are assigned with an {@link AtomicLong} sequence on save.
 */
public abstract class InMemoryRepository<T extends Identifiable> {

    private final ConcurrentHashMap<Long, T> store = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(0);

    public List<T> findAll() {
        return new ArrayList<>(store.values());
    }

    public Optional<T> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    public T save(T entity) {
        if (entity.getId() == null) {
            entity.setId(sequence.incrementAndGet());
        } else {
            sequence.accumulateAndGet(entity.getId(), Math::max);
        }
        store.put(entity.getId(), entity);
        return entity;
    }

    public boolean deleteById(Long id) {
        return store.remove(id) != null;
    }

    public long count() {
        return store.size();
    }

    public void clear() {
        store.clear();
        sequence.set(0);
    }
}
