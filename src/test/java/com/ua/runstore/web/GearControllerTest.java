package com.ua.runstore.web;

import com.ua.runstore.exception.GearNotFoundException;
import com.ua.runstore.service.GearService;
import com.ua.runstore.web.dto.GearCardDto;
import com.ua.runstore.web.dto.GearDetailDto;
import com.ua.runstore.web.dto.SpecItemDto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(GearController.class)
class GearControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private GearService gearService;

    @Test
    void list_returnsCardsJson() throws Exception {
        when(gearService.findAll(null)).thenReturn(List.of(
                new GearCardDto(1L, "Garmin Forerunner 55", "Garmin", "GPS-годинники", new BigDecimal("8499.00"), "/img.jpg")
        ));

        mockMvc.perform(get("/api/gear"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].title").value("Garmin Forerunner 55"));
    }

    @Test
    void getOne_returnsDetailJson() throws Exception {
        when(gearService.findById(1L)).thenReturn(sampleDetail(1L));

        mockMvc.perform(get("/api/gear/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.title").value("Garmin Forerunner 55"));
    }

    @Test
    void getOne_whenNotFound_returns404ErrorResponse() throws Exception {
        when(gearService.findById(999L)).thenThrow(new GearNotFoundException(999L));

        mockMvc.perform(get("/api/gear/999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.error").value("Not Found"))
                .andExpect(jsonPath("$.message").value("Спорядження з id=999 не знайдено"));
    }

    @Test
    void create_withValidBody_returns201() throws Exception {
        when(gearService.create(any())).thenReturn(sampleDetail(1L));

        String validJson = """
                {
                  "title": "Garmin Forerunner 55",
                  "brand": "Garmin",
                  "category": "GPS-годинники",
                  "price": 8499.00
                }
                """;

        mockMvc.perform(post("/api/gear")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(validJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void create_withInvalidBody_returns400ValidationErrorResponse() throws Exception {
        String invalidJson = """
                {
                  "title": "",
                  "brand": "Garmin",
                  "category": "",
                  "price": -50
                }
                """;

        mockMvc.perform(post("/api/gear")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(invalidJson))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.error").value("Bad Request"))
                .andExpect(jsonPath("$.details.length()").value(3));
    }

    @Test
    void update_whenNotFound_returns404() throws Exception {
        when(gearService.update(eq(777L), any())).thenThrow(new GearNotFoundException(777L));

        String validJson = """
                {
                  "title": "Valid Title",
                  "category": "GPS-годинники",
                  "price": 1000.00
                }
                """;

        mockMvc.perform(put("/api/gear/777")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(validJson))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404));
    }

    @Test
    void delete_returns204() throws Exception {
        mockMvc.perform(delete("/api/gear/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    void delete_whenNotFound_returns404() throws Exception {
        doThrow(new GearNotFoundException(999L)).when(gearService).delete(999L);

        mockMvc.perform(delete("/api/gear/999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404));
    }

    private GearDetailDto sampleDetail(Long id) {
        return new GearDetailDto(
                id, "Garmin Forerunner 55", "Garmin", "GPS-годинники",
                new BigDecimal("8499.00"), "GPS годинник",
                List.of("/img.jpg"), List.of(new SpecItemDto("Вага", "37 г"))
        );
    }
}
