package com.ua.runstore.repository;

import com.ua.runstore.domain.RunningGear;
import java.util.List;
import java.util.Optional;

public interface GearRepository {
    List<RunningGear> findAll();
    List<RunningGear> findByCategory(String category);
    Optional<RunningGear> findById(Long id);
    RunningGear save(RunningGear gear);
    boolean deleteById(Long id);
    void deleteAll();
}
