package com.trading_pnl_backend.trading_pnl_backend.payload;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DailyPnLDTO {
    private LocalDate date;
    private double realizedPnL;
    private double unrealizedPnL;

}
