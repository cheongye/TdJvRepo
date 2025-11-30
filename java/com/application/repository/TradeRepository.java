package com.application.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.application.model.Trade;

@Repository
public interface TradeRepository extends JpaRepository<Trade, String> {

	List<Trade> findByUserId(String userId);
	List<Trade> findByTradeRequestId(UUID tradeRequestId);
	
}
