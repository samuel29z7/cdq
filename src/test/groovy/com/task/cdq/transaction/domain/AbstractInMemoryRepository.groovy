package com.task.cdq.transaction.domain

import com.task.cdq.transaction.domain.model.AbstractEntity
import java.util.concurrent.ConcurrentHashMap

abstract class AbstractInMemoryRepository<T extends AbstractEntity, ID> {

    protected Map<ID, T> entities = new ConcurrentHashMap<>()

    T save(T entity) {
        if (entity.getId() == null) {
            throw new IllegalArgumentException("Entity ID must not be null for in-memory repository save operation.")
        }
        entities.put(entity.getId() as ID, entity)
        return entity
    }

    <S extends T> List<S> saveAll(Iterable<S> entities) {
        entities.forEach { save(it as T) }
        return entities.collect { it } as List<S>
    }

    Optional<T> findById(ID id) {
        return Optional.ofNullable(entities.get(id))
    }

    List<T> findAll() {
        return new ArrayList<>(entities.values())
    }

    void deleteById(ID id) {
        entities.remove(id)
    }
}
