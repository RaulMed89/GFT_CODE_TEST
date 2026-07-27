package com.gft.gft.domain.port.in;

import com.gft.gft.domain.model.PriceRule;

import java.time.LocalDateTime;

public interface FindPriceRuleUseCase {
    PriceRule getApplicablePrice(Long brandId, Long productId, LocalDateTime applicationDate);
}
