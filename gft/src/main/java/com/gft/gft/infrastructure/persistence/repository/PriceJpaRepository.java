package com.gft.gft.infrastructure.persistence.repository;

import com.gft.gft.infrastructure.persistence.entity.PriceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface PriceJpaRepository extends JpaRepository<PriceEntity, UUID> {

    @Query("""
            SELECT price
            FROM PriceEntity price
            WHERE price.brandId = :brandId
              AND price.productId = :productId
              AND :applicationDate BETWEEN price.startDate AND price.endDate
            ORDER BY price.priority DESC
            LIMIT 1
            """)
    Optional<PriceEntity> findApplicablePrice(
            @Param("brandId") Long brandId,
            @Param("productId") Long productId,
            @Param("applicationDate") LocalDateTime applicationDate);
}
