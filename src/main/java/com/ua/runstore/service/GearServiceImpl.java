package com.ua.runstore.service;

import com.ua.runstore.domain.RunningGear;
import com.ua.runstore.exception.GearNotFoundException;
import com.ua.runstore.repository.GearRepository;
import com.ua.runstore.service.mapper.GearMapper;
import com.ua.runstore.web.dto.GearCardDto;
import com.ua.runstore.web.dto.GearDetailDto;
import com.ua.runstore.web.dto.GearRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GearServiceImpl implements GearService {

    private final GearRepository repository;
    private final GearMapper mapper;

    public GearServiceImpl(GearRepository repository, GearMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public List<GearCardDto> findAll(String category) {
        List<RunningGear> items = (category == null || category.isBlank())
                ? repository.findAll()
                : repository.findByCategory(category);

        return items.stream()
                .map(mapper::toCardDto)
                .toList();
    }

    @Override
    public GearDetailDto findById(Long id) {
        return repository.findById(id)
                .map(mapper::toDetailDto)
                .orElseThrow(() -> new GearNotFoundException(id));
    }

    @Override
    public GearDetailDto create(GearRequest request) {
        RunningGear created = repository.save(mapper.toDomain(null, request));
        return mapper.toDetailDto(created);
    }

    @Override
    public GearDetailDto update(Long id, GearRequest request) {
        if (repository.findById(id).isEmpty()) {
            throw new GearNotFoundException(id);
        }
        RunningGear updated = repository.save(mapper.toDomain(id, request));
        return mapper.toDetailDto(updated);
    }

    @Override
    public void delete(Long id) {
        if (!repository.deleteById(id)) {
            throw new GearNotFoundException(id);
        }
    }
}
