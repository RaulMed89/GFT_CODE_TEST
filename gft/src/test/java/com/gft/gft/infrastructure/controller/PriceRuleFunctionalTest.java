package com.gft.gft.infrastructure.controller;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(properties = {"spring.jpa.defer-datasource-initialization=true", "spring.sql.init.mode=never"})
@Sql("/price-rules-functional-test.sql")
@AutoConfigureMockMvc
@ActiveProfiles("test")
class PriceRuleFunctionalTest {

    @Autowired
    private MockMvc mockMvc;

    @ParameterizedTest
    @CsvSource({
            "2020-06-14T10:00:00, 1, 35.5, 2020-06-14T00:00:00, 2020-12-31T23:59:59",
            "2020-06-14T16:00:00, 2, 25.45, 2020-06-14T15:00:00, 2020-06-14T18:30:00",
            "2020-06-14T21:00:00, 1, 35.5, 2020-06-14T00:00:00, 2020-12-31T23:59:59",
            "2020-06-15T10:00:00, 3, 30.5, 2020-06-15T00:00:00, 2020-06-15T11:00:00",
            "2020-06-16T21:00:00, 4, 38.95, 2020-06-15T16:00:00, 2020-12-31T23:59:59"
    })
    void returnsExpectedPrice(String applicationDate, String expectedPriceList, double expectedPrice, String expectedStartDate, String expectedEndDate) throws Exception {
        mockMvc.perform(get("/Ecommerce/PriceRule/price")
                        .param("brandId", "1")
                        .param("productId", "35455")
                        .param("applicationDate", applicationDate))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.productId").value(35455))
                .andExpect(jsonPath("$.brandId").value(1))
                .andExpect(jsonPath("$.priceList").value(expectedPriceList))
                .andExpect(jsonPath("$.price").value(expectedPrice))
                .andExpect(jsonPath("$.startDate").value(expectedStartDate))
                .andExpect(jsonPath("$.endDate").value(expectedEndDate));
    }

    @Test
    void returnsNotFound() throws Exception {
        mockMvc.perform(get("/Ecommerce/PriceRule/price")
                        .param("brandId", "1")
                        .param("productId", "99999")
                        .param("applicationDate", "2020-06-14T16:00:00"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("No se encontró un precio aplicable"));
    }

    @Test
    void rejectsInvalidDate() throws Exception {
        mockMvc.perform(get("/Ecommerce/PriceRule/price")
                        .param("brandId", "1")
                        .param("productId", "35455")
                        .param("applicationDate", "invalid-date"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Formato inválido para el parámetro: applicationDate"));
    }

    @Test
    void rejectsMissingParameter() throws Exception {
        mockMvc.perform(get("/Ecommerce/PriceRule/price")
                        .param("brandId", "1")
                        .param("applicationDate", "2020-06-14T16:00:00"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Parámetro obligatorio ausente: productId"));
    }
}
