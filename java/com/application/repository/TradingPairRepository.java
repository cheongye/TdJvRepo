package com.application.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.application.model.TradingPair;

@Repository
public interface TradingPairRepository extends JpaRepository<TradingPair, String> {
    Optional<TradingPair> findBySymbol(String symbol);
}
