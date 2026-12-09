package com.ua.runstore;

import com.jayway.jsonpath.JsonPath;
import com.ua.runstore.repository.GearRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class GearApiIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private GearRepository repository;

    @BeforeEach
    void clearState() {
        repository.deleteAll();
    }

    private long givenGear(String title, String category, String price) throws Exception {
        String body = """
                {
                  "title": "%s",
                  "brand": "TestBrand",
                  "category": "%s",
                  "price": %s,
                  "description": "Тестовий опис",
                  "previewImageUrl": "/images/test.jpg",
                  "galleryUrls": ["/images/test.jpg"],
                  "specifications": [{"title": "Вага", "value": "200 г"}]
                }
                """.formatted(title, category, price);

        MvcResult result = mockMvc.perform(post("/api/gear")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isCreated())
                .andReturn();

        Number id = JsonPath.read(result.getResponse().getContentAsString(), "$.id");
        return id.longValue();
    }

    @Test
    void getAll_returnsExactlyWhatTestCreated() throws Exception {
        givenGear("Товар A", "Категорія 1", "1200.00");
        givenGear("Товар B", "Категорія 2", "2400.00");

        mockMvc.perform(get("/api/gear"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }

    @Test
    void filterByCategory_returnsOnlyMatchingItems() throws Exception {
        givenGear("Garmin 55", "GPS-годинники", "8499.00");
        givenGear("ASICS Novablast", "Бігові кросівки", "6290.00");

        mockMvc.perform(get("/api/gear").param("category", "GPS-годинники"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].title").value("Garmin 55"));
    }

    @Test
    void fullCrudLifecycle_worksEndToEnd() throws Exception {
        long id = givenGear("Початкова назва", "Аксесуари", "990.00");

        mockMvc.perform(get("/api/gear/" + id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Початкова назва"));

        String updateBody = """
                {
                  "title": "Оновлена назва",
                  "brand": "Salomon",
                  "category": "Аксесуари",
                  "price": 1150.00
                }
                """;

        mockMvc.perform(put("/api/gear/" + id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(updateBody))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Оновлена назва"))
                .andExpect(jsonPath("$.price").value(1150.00));

        mockMvc.perform(delete("/api/gear/" + id))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/gear/" + id))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404));
    }

    @Test
    void createWithInvalidPayload_returns400ErrorResponse() throws Exception {
        String invalidBody = """
                {
                  "title": "   ",
                  "category": "",
                  "price": -10
                }
                """;

        mockMvc.perform(post("/api/gear")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(invalidBody))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.error").value("Bad Request"))
                .andExpect(jsonPath("$.details").isArray());
    }
}
