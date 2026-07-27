package com.gft.gft.domain.port.out;

import com.gft.gft.domain.model.PriceRule;

import java.time.LocalDateTime;
import java.util.Optional;

public interface PriceRuleRepositoryPort {
    Optional<PriceRule> findApplicablePrice(Long brandId, Long productId, LocalDateTime applicationDate);
}
