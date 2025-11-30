package com.trading_pnl_backend.trading_pnl_backend.payload;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TransactionDTO {
    private String instrument;
    private LocalDate transactionDate;
    private int quantity;
    private double price;
    private String type;
}
