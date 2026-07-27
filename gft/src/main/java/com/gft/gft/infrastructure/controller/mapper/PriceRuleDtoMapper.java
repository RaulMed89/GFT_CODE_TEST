package com.gft.gft.infrastructure.controller.mapper;

import com.gft.gft.domain.model.PriceRule;
import com.gft.gft.infrastructure.controller.dto.out.PriceRuleOut;
import org.springframework.stereotype.Component;

@Component
public class PriceRuleDtoMapper {

    public PriceRuleOut toDto(PriceRule price) {
        if (price == null) {
            return null;
        }

        return new PriceRuleOut(
                price.productId(),
                price.brandId(),
                price.priceList(),
                price.startDate(),
                price.endDate(),
                price.price());
    }
}
