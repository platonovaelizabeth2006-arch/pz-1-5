package com.ua.runstore.service;

import com.ua.runstore.domain.RunningGear;
import com.ua.runstore.domain.SpecItem;
import com.ua.runstore.exception.GearNotFoundException;
import com.ua.runstore.repository.GearRepository;
import com.ua.runstore.service.mapper.GearMapper;
import com.ua.runstore.web.dto.GearCardDto;
import com.ua.runstore.web.dto.GearDetailDto;
import com.ua.runstore.web.dto.GearRequest;
import com.ua.runstore.web.dto.SpecItemDto;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class GearServiceImplTest {

    private final GearRepository repository = mock(GearRepository.class);
    private final GearMapper mapper = new GearMapper();
    private final GearService service = new GearServiceImpl(repository, mapper);

    @Test
    void findAll_withoutCategory_returnsMappedCards() {
        RunningGear gear = sampleGear(1L, "Garmin Forerunner 55", "GPS-годинники");
        when(repository.findAll()).thenReturn(List.of(gear));

        List<GearCardDto> result = service.findAll(null);

        assertThat(result).hasSize(1);
        assertThat(result.getFirst().title()).isEqualTo("Garmin Forerunner 55");
        verify(repository).findAll();
        verify(repository, never()).findByCategory(any());
    }

    @Test
    void findAll_withCategory_delegatesToFindByCategory() {
        RunningGear gear = sampleGear(1L, "Garmin Forerunner 55", "GPS-годинники");
        when(repository.findByCategory("GPS-годинники")).thenReturn(List.of(gear));

        List<GearCardDto> result = service.findAll("GPS-годинники");

        assertThat(result).hasSize(1);
        verify(repository).findByCategory("GPS-годинники");
    }

    @Test
    void findById_returnsDetailWhenExists() {
        when(repository.findById(1L)).thenReturn(Optional.of(sampleGear(1L, "Polar H10", "Датчики")));

        GearDetailDto detail = service.findById(1L);

        assertThat(detail.id()).isEqualTo(1L);
        assertThat(detail.title()).isEqualTo("Polar H10");
    }

    @Test
    void findById_throwsWhenNotFound() {
        when(repository.findById(999L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.findById(999L))
                .isInstanceOf(GearNotFoundException.class);
    }

    @Test
    void create_savesAndReturnsDetail() {
        GearRequest request = new GearRequest(
                "Hoka Clifton 9", "Hoka", "Бігові кросівки",
                new BigDecimal("6490.00"), "Опис", "/img.jpg",
                List.of("/img.jpg"), List.of(new SpecItemDto("Вага", "248 г"))
        );
        when(repository.save(any())).thenAnswer(inv -> {
            RunningGear saved = inv.getArgument(0);
            saved.setId(10L);
            return saved;
        });

        GearDetailDto created = service.create(request);

        assertThat(created.id()).isEqualTo(10L);
        assertThat(created.title()).isEqualTo("Hoka Clifton 9");
        verify(repository).save(any(RunningGear.class));
    }

    @Test
    void update_throwsWhenNotFound() {
        when(repository.findById(404L)).thenReturn(Optional.empty());
        GearRequest request = new GearRequest(
                "Test", "Brand", "Cat", BigDecimal.TEN, null, null, null, null
        );

        assertThatThrownBy(() -> service.update(404L, request))
                .isInstanceOf(GearNotFoundException.class);
        verify(repository, never()).save(any());
    }

    @Test
    void delete_throwsWhenNotFound() {
        when(repository.deleteById(404L)).thenReturn(false);

        assertThatThrownBy(() -> service.delete(404L))
                .isInstanceOf(GearNotFoundException.class);
    }

    private RunningGear sampleGear(Long id, String title, String category) {
        return new RunningGear(
                id, title, "Brand", category, new BigDecimal("1000.00"),
                "Desc", "/img.jpg", List.of("/img.jpg"), List.of(new SpecItem("Вага", "100 г"))
        );
    }
}
