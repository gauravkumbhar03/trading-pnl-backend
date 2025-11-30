package com.trading_pnl_backend.trading_pnl_backend.service;

import com.trading_pnl_backend.trading_pnl_backend.payload.PnLDTO;

public interface PnLService {
    PnLDTO calculatePnLByInstrument(String instrument, double currentMarketPrice);

}
