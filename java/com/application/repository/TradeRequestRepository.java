package com.application.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.application.model.TradeRequest;

@Repository
public interface TradeRequestRepository extends JpaRepository<TradeRequest, String> {

	TradeRequest findByTradeRequestId(UUID uuid);

	List<TradeRequest> findByUserId(String userId);

}
