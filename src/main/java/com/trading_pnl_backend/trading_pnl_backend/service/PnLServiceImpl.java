package com.trading_pnl_backend.trading_pnl_backend.service;

import com.trading_pnl_backend.trading_pnl_backend.model.Transaction;
import com.trading_pnl_backend.trading_pnl_backend.payload.PnLDTO;
import com.trading_pnl_backend.trading_pnl_backend.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PnLServiceImpl implements PnLService {

    @Autowired
    private TransactionRepository transactionRepository;

    @Override
    public PnLDTO calculatePnLByInstrument(String instrument, double marketPrice) {

        List<Transaction> transactions = transactionRepository.findByInstrument(instrument);

        double totalBought = 0;
        int totalQuantity = 0;
        double realizedPnL = 0;

        for (Transaction t : transactions) {

            if (t.getType().equalsIgnoreCase("BUY")) {

                totalBought += t.getPrice() * t.getQuantity();
                totalQuantity += t.getQuantity();

            } else if (t.getType().equalsIgnoreCase("SELL")) {

                double averagePrice = totalBought / totalQuantity;

                realizedPnL += (t.getPrice() - averagePrice) * t.getQuantity();

                totalQuantity -= t.getQuantity();
                totalBought -= averagePrice * t.getQuantity();
            }
        }

        double averagePriceRemaining = totalQuantity > 0 ? totalBought / totalQuantity : 0;

        // Correct Unrealized PnL formula
        double unrealizedPnL = (marketPrice - averagePriceRemaining) * totalQuantity;

        PnLDTO dto = new PnLDTO();
        dto.setInstrument(instrument);
        dto.setTotalQuantity(totalQuantity);
        dto.setAveragePrice(averagePriceRemaining);
        dto.setRealizedPnL(realizedPnL);
        dto.setUnrealizedPnL(unrealizedPnL);

        return dto;
    }
}
