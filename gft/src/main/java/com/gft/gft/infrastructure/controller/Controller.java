package com.gft.gft.infrastructure.controller;

import com.gft.gft.domain.port.in.FindPriceRuleUseCase;
import com.gft.gft.infrastructure.controller.dto.out.PriceRuleOut;
import com.gft.gft.infrastructure.controller.mapper.PriceRuleDtoMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
@RequestMapping("Ecommerce/PriceRule")
@Tag(name = "Price Rule", description = "Price queries for ecommerce Zara products")
@RequiredArgsConstructor
public class Controller {

    private final FindPriceRuleUseCase priceService;
    private final PriceRuleDtoMapper priceRuleDtoMapper;

    @GetMapping(value = "/price", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Get applicable price")
    @ApiResponse(responseCode = "200", description = "Applicable price found")
    public ResponseEntity<PriceRuleOut> getPrice(
            @RequestParam Long brandId,
            @RequestParam Long productId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime applicationDate) {

        PriceRuleOut priceRule = priceRuleDtoMapper.toDto(
                priceService.getApplicablePrice(brandId, productId, applicationDate));
        return ResponseEntity.ok(priceRule);
    }
}
