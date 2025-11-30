package com.trading_pnl_backend.trading_pnl_backend.payload;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PnLDTO {
    private String instrument;
    private int totalQuantity; // net quantity
    private double averagePrice; // weighted average price for buys
    private double realizedPnL; // P&L from sells
    private double unrealizedPnL; // P&L for remaining positions (if needed)
}
