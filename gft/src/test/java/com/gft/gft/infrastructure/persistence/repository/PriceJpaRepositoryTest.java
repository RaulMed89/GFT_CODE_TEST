package com.gft.gft.infrastructure.persistence.repository;

import com.gft.gft.infrastructure.persistence.entity.PriceEntity;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest(properties = "spring.sql.init.mode=never")
@Sql("/price-rules-functional-test.sql")
class PriceJpaRepositoryTest {

    @Autowired
    private PriceJpaRepository priceJpaRepository;

    @Test
    void selectsHighestPriority() {
        Optional<PriceEntity> price = priceJpaRepository.findApplicablePrice(1L, 35455L, LocalDateTime.of(2020, 6, 14, 16, 0));

        assertThat(price).isPresent();
        assertThat(price.orElseThrow().getPriceList()).isEqualTo("2");
        assertThat(price.orElseThrow().getPriority()).isEqualTo(1);
        assertThat(price.orElseThrow().getPrice()).isEqualByComparingTo("25.45");
    }

    @Test
    void selectsBasePrice() {
        Optional<PriceEntity> price = priceJpaRepository.findApplicablePrice(1L, 35455L, LocalDateTime.of(2020, 6, 14, 21, 0));

        assertThat(price).isPresent();
        assertThat(price.orElseThrow().getPriceList()).isEqualTo("1");
        assertThat(price.orElseThrow().getPriority()).isZero();
        assertThat(price.orElseThrow().getPrice()).isEqualByComparingTo("35.50");
    }

    @Test
    void includesStartAndEndDates() {
        Optional<PriceEntity> atStart = priceJpaRepository.findApplicablePrice(
                1L, 35455L, LocalDateTime.of(2020, 6, 14, 15, 0));
        Optional<PriceEntity> atEnd = priceJpaRepository.findApplicablePrice(
                1L, 35455L, LocalDateTime.of(2020, 6, 14, 18, 30));

        assertThat(atStart).isPresent();
        assertThat(atStart.orElseThrow().getPriceList()).isEqualTo("2");
        assertThat(atEnd).isPresent();
        assertThat(atEnd.orElseThrow().getPriceList()).isEqualTo("2");
    }

    @Test
    void returnsEmptyWhenNoPriceMatches() {
        Optional<PriceEntity> price = priceJpaRepository.findApplicablePrice(
                2L, 35455L, LocalDateTime.of(2020, 6, 14, 16, 0));

        assertThat(price).isEmpty();
    }

}
