package com.gft.gft.infrastructure.persistence.mapper;

import com.gft.gft.domain.model.PriceRule;
import com.gft.gft.infrastructure.persistence.entity.PriceEntity;
import org.springframework.stereotype.Component;

@Component
public class PriceEntityMapper {

    public PriceRule toDomain(PriceEntity priceEntity) {
        if (priceEntity == null) {
            return null;
        }

        return new PriceRule(
                priceEntity.getProductId(),
                priceEntity.getBrandId(),
                priceEntity.getPriceList(),
                priceEntity.getStartDate(),
                priceEntity.getEndDate(),
                priceEntity.getPrice());
    }
}
