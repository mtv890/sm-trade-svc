package com.shilton.smtradesvc.mapper;

import com.shilton.smtradesvc.controller.dto.CreateTradeRequest;
import com.shilton.smtradesvc.controller.dto.TradeResponse;
import com.shilton.smtradesvc.domain.trade.Trade;

import java.time.LocalDate;


public class TradeMapper {

    public static Trade toEntity(CreateTradeRequest request, String userId) {
        Trade trade = new Trade();
        trade.setQuantity(request.quantity());
        trade.setTradeType(request.tradeType());
        trade.setPrice(request.price());
        trade.setStockSymbol(request.stockSymbol());
        trade.setUserId(userId);
        trade.setTimeStamp(LocalDate.now());
        return trade;
    }

    public static TradeResponse toResponse(Trade trade) {
        return new TradeResponse(
                trade.getTransactionId(),
                trade.getQuantity(),
                trade.getTradeType(),
                trade.getPrice(),
                trade.getStockSymbol(),
                trade.getTimeStamp()
        );
    }
}

