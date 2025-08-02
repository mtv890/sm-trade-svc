package com.shilton.smtradesvc.exception;

public class BadTradeRequestException extends RuntimeException {
    public BadTradeRequestException(String message) {
        super(message);
    }
}
