package com.gft.gft.infrastructure.controller.dto.out;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PriceRuleOut(
        Long productId,
        Long brandId,
        String priceList,
        LocalDateTime startDate,
        LocalDateTime endDate,
        BigDecimal price
) {
}
