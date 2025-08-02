package com.shilton.smtradesvc.repository;

import com.shilton.smtradesvc.domain.trade.Trade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface TradeRepository extends JpaRepository<Trade, Long> {
    Optional<Trade> findTradeByTransactionId(Long transactionId);

    //@Query("SELECT t FROM Trade t WHERE t.userId = :userId")
    List<Trade> findTradesByUserId(String userId);
}
