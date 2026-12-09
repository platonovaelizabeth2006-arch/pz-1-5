package com.ua.runstore.web;

import com.ua.runstore.service.GearService;
import com.ua.runstore.web.dto.GearCardDto;
import com.ua.runstore.web.dto.GearDetailDto;
import com.ua.runstore.web.dto.GearRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/gear")
public class GearController {

    private final GearService gearService;

    public GearController(GearService gearService) {
        this.gearService = gearService;
    }

    @GetMapping
    public List<GearCardDto> list(@RequestParam(required = false) String category) {
        return gearService.findAll(category);
    }

    @GetMapping("/{id}")
    public GearDetailDto getOne(@PathVariable Long id) {
        return gearService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public GearDetailDto create(@Valid @RequestBody GearRequest request) {
        return gearService.create(request);
    }

    @PutMapping("/{id}")
    public GearDetailDto update(@PathVariable Long id, @Valid @RequestBody GearRequest request) {
        return gearService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        gearService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
