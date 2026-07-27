package com.gft.gft.infrastructure.persistence.mapper;

import com.gft.gft.domain.model.PriceRule;
import com.gft.gft.infrastructure.persistence.entity.PriceEntity;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;

class PriceEntityMapperTest {

    private final PriceEntityMapper mapper = new PriceEntityMapper();

    @Test
    void mapsEntityToDomain() {
        PriceEntity entity = new PriceEntity();
        entity.setProductId(35455L);
        entity.setBrandId(1L);
        entity.setPriceList("2");
        entity.setStartDate(LocalDateTime.of(2020, 6, 14, 15, 0));
        entity.setEndDate(LocalDateTime.of(2020, 6, 14, 18, 30));
        entity.setPrice(new BigDecimal("25.45"));

        PriceRule result = mapper.toDomain(entity);

        assertThat(result).isEqualTo(new PriceRule(
                35455L,
                1L,
                "2",
                LocalDateTime.of(2020, 6, 14, 15, 0),
                LocalDateTime.of(2020, 6, 14, 18, 30),
                new BigDecimal("25.45")));
    }

    @Test
    void returnsNullForNullEntity() {
        assertThat(mapper.toDomain(null)).isNull();
    }
}
