package com.gft.gft.application;

import com.gft.gft.domain.exception.PriceNotFoundException;
import com.gft.gft.domain.model.PriceRule;
import com.gft.gft.domain.port.in.FindPriceRuleUseCase;
import com.gft.gft.domain.port.out.PriceRuleRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class PriceService implements FindPriceRuleUseCase {

    private final PriceRuleRepositoryPort priceRepository;

    @Override
    public PriceRule getApplicablePrice(Long brandId, Long productId, LocalDateTime applicationDate) {
        return priceRepository.findApplicablePrice(brandId, productId, applicationDate)
                .orElseThrow(PriceNotFoundException::new);
    }
}
