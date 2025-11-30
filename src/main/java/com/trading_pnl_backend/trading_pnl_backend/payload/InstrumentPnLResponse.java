package com.trading_pnl_backend.trading_pnl_backend.payload;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class InstrumentPnLResponse {
    private String status;
    private String message;
    private List<InstrumentPnLDTO> data;
}
