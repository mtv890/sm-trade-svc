package com.shilton.smtradesvc.controller.dto;

import com.shilton.smtradesvc.domain.trade.TradeType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateTradeRequest(
        @NotNull Integer quantity,
        @NotNull TradeType tradeType,
        @NotNull Double price,
        @NotBlank String stockSymbol
) {}

