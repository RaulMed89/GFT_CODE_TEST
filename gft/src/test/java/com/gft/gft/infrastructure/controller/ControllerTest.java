package com.gft.gft.infrastructure.controller;

import com.gft.gft.domain.exception.PriceNotFoundException;
import com.gft.gft.domain.model.PriceRule;
import com.gft.gft.domain.port.in.FindPriceRuleUseCase;
import com.gft.gft.infrastructure.controller.dto.out.PriceRuleOut;
import com.gft.gft.infrastructure.controller.mapper.PriceRuleDtoMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@WebMvcTest(Controller.class)
class ControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private FindPriceRuleUseCase findPriceRuleUseCase;

    @MockBean
    private PriceRuleDtoMapper priceRuleDtoMapper;

    @Test
    void returnsPrice() throws Exception {
        PriceRule priceRule = createPriceRule();
        PriceRuleOut priceRuleOut = createPriceRuleOut();

        when(findPriceRuleUseCase.getApplicablePrice(any(Long.class), any(Long.class), any(LocalDateTime.class)))
                .thenReturn(priceRule);
        when(priceRuleDtoMapper.toDto(any())).thenReturn(priceRuleOut);

        mockMvc.perform(MockMvcRequestBuilders.get("/Ecommerce/PriceRule/price")
                        .param("brandId", "1")
                        .param("productId", "35455")
                        .param("applicationDate", "2020-06-14T16:00:00")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.jsonPath("$.productId").value(35455))
                .andExpect(MockMvcResultMatchers.jsonPath("$.brandId").value(1))
                .andExpect(MockMvcResultMatchers.jsonPath("$.priceList").value("2"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.price").value(25.45))
                .andExpect(MockMvcResultMatchers.jsonPath("$.startDate").value("2020-06-14T15:00:00"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.endDate").value("2020-06-14T18:30:00"));
    }

    @Test
    void returnsNotFound() throws Exception {
        when(findPriceRuleUseCase.getApplicablePrice(any(Long.class), any(Long.class), any(LocalDateTime.class)))
                .thenThrow(new PriceNotFoundException());

        mockMvc.perform(MockMvcRequestBuilders.get("/Ecommerce/PriceRule/price")
                        .param("brandId", "1")
                        .param("productId", "99999")
                        .param("applicationDate", "2020-06-14T16:00:00")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.status().isNotFound())
                .andExpect(MockMvcResultMatchers.content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.jsonPath("$.message").value("No se encontró un precio aplicable"));
    }

    private PriceRule createPriceRule() {
        return new PriceRule(
                35455L,
                1L,
                "2",
                LocalDateTime.of(2020, 6, 14, 15, 0),
                LocalDateTime.of(2020, 6, 14, 18, 30),
                BigDecimal.valueOf(25.45));
    }

    private PriceRuleOut createPriceRuleOut() {
        return new PriceRuleOut(
                35455L,
                1L,
                "2",
                LocalDateTime.of(2020, 6, 14, 15, 0),
                LocalDateTime.of(2020, 6, 14, 18, 30),
                BigDecimal.valueOf(25.45));
    }
}
