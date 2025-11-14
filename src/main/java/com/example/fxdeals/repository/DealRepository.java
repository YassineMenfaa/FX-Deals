package com.example.fxdeals.repository;

import com.example.fxdeals.model.DealEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface DealRepository extends JpaRepository<DealEntity, Long> {
    Optional<DealEntity> findByDealUniqueId(String id);
}
