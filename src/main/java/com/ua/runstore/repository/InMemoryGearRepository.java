package com.ua.runstore.repository;

import com.ua.runstore.domain.RunningGear;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemoryGearRepository implements GearRepository {

    private final Map<Long, RunningGear> storage = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    @Override
    public List<RunningGear> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public List<RunningGear> findByCategory(String category) {
        return storage.values().stream()
                .filter(g -> g.getCategory() != null && g.getCategory().equalsIgnoreCase(category))
                .toList();
    }

    @Override
    public Optional<RunningGear> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public RunningGear save(RunningGear gear) {
        if (gear.getId() == null) {
            gear.setId(idGenerator.getAndIncrement());
        }
        storage.put(gear.getId(), gear);
        return gear;
    }

    @Override
    public boolean deleteById(Long id) {
        return storage.remove(id) != null;
    }

    @Override
    public void deleteAll() {
        storage.clear();
        idGenerator.set(1);
    }
}
