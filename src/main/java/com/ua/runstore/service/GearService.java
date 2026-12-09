package com.ua.runstore.service;

import com.ua.runstore.web.dto.GearCardDto;
import com.ua.runstore.web.dto.GearDetailDto;
import com.ua.runstore.web.dto.GearRequest;
import java.util.List;

public interface GearService {
    List<GearCardDto> findAll(String category);
    GearDetailDto findById(Long id);
    GearDetailDto create(GearRequest request);
    GearDetailDto update(Long id, GearRequest request);
    void delete(Long id);
}
