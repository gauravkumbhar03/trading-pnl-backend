package com.trading_pnl_backend.trading_pnl_backend.exception;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class ApiException extends RuntimeException {
    public ApiException(String s) {
        super(s);
    }
}

