package com.gft.gft.infrastructure.controller.mapper;

import com.gft.gft.domain.model.PriceRule;
import com.gft.gft.infrastructure.controller.dto.out.PriceRuleOut;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;

class PriceRuleDtoMapperTest {

    private final PriceRuleDtoMapper mapper = new PriceRuleDtoMapper();

    @Test
    void mapsDomainToDto() {
        PriceRule priceRule = new PriceRule(
                35455L,
                1L,
                "2",
                LocalDateTime.of(2020, 6, 14, 15, 0),
                LocalDateTime.of(2020, 6, 14, 18, 30),
                new BigDecimal("25.45"));

        PriceRuleOut result = mapper.toDto(priceRule);

        assertThat(result).isEqualTo(new PriceRuleOut(
                35455L,
                1L,
                "2",
                LocalDateTime.of(2020, 6, 14, 15, 0),
                LocalDateTime.of(2020, 6, 14, 18, 30),
                new BigDecimal("25.45")));
    }

    @Test
    void returnsNullForNullDomain() {
        assertThat(mapper.toDto(null)).isNull();
    }
}
