package com.shilton.smtradesvc.service;

import com.shilton.smtradesvc.domain.stock.Stock;

import java.util.List;

public interface IStockService {
    Stock getStockByStockSymbol(String stockSymbol);

    List<Stock> getAllStocks();

    Stock updateStock(Stock s);

    void deleteStockByStockSymbol(String stockSymbol);
}
