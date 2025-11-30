package com.trading_pnl_backend.trading_pnl_backend.payload;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DashboardSummaryDTO {
    private double totalPortfolioValue;
    private double totalInvested;
    private double totalRealizedPnL;
    private double totalUnrealizedPnL;
    private int holdingsCount;
    private int totalTrades;
    private double winRatio; //
}