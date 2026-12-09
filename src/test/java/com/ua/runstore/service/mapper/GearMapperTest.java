package com.ua.runstore.service.mapper;

import com.ua.runstore.domain.RunningGear;
import com.ua.runstore.domain.SpecItem;
import com.ua.runstore.web.dto.GearCardDto;
import com.ua.runstore.web.dto.GearDetailDto;
import com.ua.runstore.web.dto.GearRequest;
import com.ua.runstore.web.dto.SpecItemDto;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class GearMapperTest {

    private final GearMapper mapper = new GearMapper();

    @Test
    void toCardDto_mapsSummaryFields() {
        RunningGear gear = new RunningGear(
                5L, "ASICS Novablast 4", "ASICS", "Бігові кросівки",
                new BigDecimal("6290.00"), "Опис", "/main.jpg",
                List.of("/main.jpg"), List.of(new SpecItem("Drop", "8 мм"))
        );

        GearCardDto card = mapper.toCardDto(gear);

        assertThat(card.id()).isEqualTo(5L);
        assertThat(card.title()).isEqualTo("ASICS Novablast 4");
        assertThat(card.category()).isEqualTo("Бігові кросівки");
        assertThat(card.price()).isEqualByComparingTo("6290.00");
    }

    @Test
    void toDetailDto_andToDomain_mapNestedSpecifications() {
        GearRequest request = new GearRequest(
                "Polar H10", "Polar", "Датчики",
                new BigDecimal("4190.00"), "Датчик пульсу", "/polar.jpg",
                List.of("/polar.jpg"), List.of(new SpecItemDto("Батарея", "400 год"))
        );

        RunningGear domain = mapper.toDomain(3L, request);
        GearDetailDto detail = mapper.toDetailDto(domain);

        assertThat(detail.id()).isEqualTo(3L);
        assertThat(detail.specifications()).hasSize(1);
        assertThat(detail.specifications().getFirst().title()).isEqualTo("Батарея");
    }
}
