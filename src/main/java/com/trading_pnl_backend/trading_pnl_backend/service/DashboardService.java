package com.trading_pnl_backend.trading_pnl_backend.service;

import com.trading_pnl_backend.trading_pnl_backend.payload.*;

import java.util.List;

public interface DashboardService {
    DashboardSummaryDTO getDashboardSummary();

    // 2. Get daily PnL for last N days
    List<DailyPnLDTO> getDailyPnL();

    // 3. Get PnL grouped by instrument
    List<InstrumentPnLDTO> getPnLByInstrument();

    // 4. Optional: Get portfolio holdings summary
    List<HoldingsDTO> getPortfolioHoldings();

    // 5. Optional: Get transactions summary (total BUY/SELL per instrument)
    List<TransactionSummaryDTO> getTransactionSummary();}
