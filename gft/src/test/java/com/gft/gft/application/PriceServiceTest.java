package com.gft.gft.application;

import com.gft.gft.domain.exception.PriceNotFoundException;
import com.gft.gft.domain.model.PriceRule;
import com.gft.gft.domain.port.out.PriceRuleRepositoryPort;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PriceServiceTest {

    @Mock
    private PriceRuleRepositoryPort repository;

    @InjectMocks
    private PriceService service;

    @Test
    void returnsPrice() {
        LocalDateTime applicationDate = LocalDateTime.of(2020, 6, 14, 16, 0);
        PriceRule expectedPrice = new PriceRule(
                35455L,
                1L,
                "2",
                LocalDateTime.of(2020, 6, 14, 15, 0),
                LocalDateTime.of(2020, 6, 14, 18, 30),
                new BigDecimal("25.45"));
        when(repository.findApplicablePrice(1L, 35455L, applicationDate))
                .thenReturn(Optional.of(expectedPrice));

        PriceRule result = service.getApplicablePrice(1L, 35455L, applicationDate);

        assertThat(result).isEqualTo(expectedPrice);
        verify(repository).findApplicablePrice(1L, 35455L, applicationDate);
    }

    @Test
    void throwsExceptionWhenPriceDoesNotExist() {
        LocalDateTime applicationDate = LocalDateTime.of(2020, 6, 14, 16, 0);
        when(repository.findApplicablePrice(1L, 99999L, applicationDate))
                .thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.getApplicablePrice(1L, 99999L, applicationDate))
                .isInstanceOf(PriceNotFoundException.class)
                .hasMessage("No se encontró un precio aplicable");
        verify(repository).findApplicablePrice(1L, 99999L, applicationDate);
    }
}
