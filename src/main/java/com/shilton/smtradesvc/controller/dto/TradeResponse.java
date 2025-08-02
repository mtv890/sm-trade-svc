package com.shilton.smtradesvc.controller.dto;

import com.shilton.smtradesvc.domain.trade.TradeType;

import java.time.LocalDate;

public record TradeResponse(
        Long transactionId,
        Integer quantity,
        TradeType tradeType,
        Double price,
        String stockSymbol,
        LocalDate timeStamp
) {


}
