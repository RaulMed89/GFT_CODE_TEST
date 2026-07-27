package com.gft.gft.domain.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PriceRule(
        Long productId,
        Long brandId,
        String priceList,
        LocalDateTime startDate,
        LocalDateTime endDate,
        BigDecimal price
) {
}
