package com.shilton.smtradesvc.controller.dto;

import lombok.Builder;
import java.math.BigDecimal;

@Builder
public record HoldingRequest(
        String userId,
        String stockSymbol,
        BigDecimal quantity
) {
}