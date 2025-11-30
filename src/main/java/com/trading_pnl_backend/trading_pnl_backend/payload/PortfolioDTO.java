package com.trading_pnl_backend.trading_pnl_backend.payload;

import lombok.Data;

import java.util.List;

@Data
public class PortfolioDTO {
    private double totalInvested;
    private double currentValue;
    private double realizedPnL;
    private double unrealizedPnL;
    private double totalPnL;
    private List<HoldingsDTO> holdings;
}

