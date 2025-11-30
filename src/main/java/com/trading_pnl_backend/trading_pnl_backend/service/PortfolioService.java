package com.trading_pnl_backend.trading_pnl_backend.service;

import com.trading_pnl_backend.trading_pnl_backend.payload.HoldingsDTO;
import com.trading_pnl_backend.trading_pnl_backend.payload.PortfolioDTO;

import java.util.List;
import java.util.Map;

public interface PortfolioService {
    PortfolioDTO getPortfolioSummary();

    List<HoldingsDTO> getHoldings();

    Map<String, Double> getBestAndWorstPerforming();
}
