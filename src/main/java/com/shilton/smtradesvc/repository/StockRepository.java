package com.shilton.smtradesvc.repository;

import com.shilton.smtradesvc.domain.stock.Stock;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StockRepository extends JpaRepository<Stock, String> {
    Optional<Stock> findStockByStockSymbol(String stockSymbol);
    void deleteStockByStockSymbol(String stockSymbol);


}
