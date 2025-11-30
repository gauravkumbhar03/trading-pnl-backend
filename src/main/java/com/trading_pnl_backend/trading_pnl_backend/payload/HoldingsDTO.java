package com.trading_pnl_backend.trading_pnl_backend.payload;

import lombok.Data;

@Data
public class HoldingsDTO {
    private String instrument;
    private int quantity;
    private double averagePrice;
    private double currentMarketPrice;
    private double investedAmount;
    private double currentValue;
    private double unrealizedPnL;
}
