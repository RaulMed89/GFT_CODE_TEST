package com.gft.gft.infrastructure.persistence.adapter;

import com.gft.gft.domain.model.PriceRule;
import com.gft.gft.domain.port.out.PriceRuleRepositoryPort;
import com.gft.gft.infrastructure.persistence.mapper.PriceEntityMapper;
import com.gft.gft.infrastructure.persistence.repository.PriceJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class PriceRepositoryAdapter implements PriceRuleRepositoryPort {

    private final PriceJpaRepository priceJpaRepository;
    private final PriceEntityMapper priceEntityMapper;

    @Override
    public Optional<PriceRule> findApplicablePrice(Long brandId, Long productId, LocalDateTime applicationDate) {
        return priceJpaRepository.findApplicablePrice(brandId, productId, applicationDate)
                .map(priceEntityMapper::toDomain);
    }
}
