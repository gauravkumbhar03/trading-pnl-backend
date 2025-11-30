package com.trading_pnl_backend.trading_pnl_backend.service;

import com.trading_pnl_backend.trading_pnl_backend.model.Transaction;
import com.trading_pnl_backend.trading_pnl_backend.payload.HoldingsDTO;
import com.trading_pnl_backend.trading_pnl_backend.payload.PortfolioDTO;
import com.trading_pnl_backend.trading_pnl_backend.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor

public class PortfolioServiceImpl implements PortfolioService {
        @Autowired
    private final TransactionRepository transactionRepository;

    @Override
    public PortfolioDTO getPortfolioSummary() {

        List<Transaction> allTransactions = transactionRepository.findAll();

        // Group by instrument
        Map<String, List<Transaction>> grouped =
                allTransactions.stream()
                        .collect(Collectors.groupingBy(Transaction::getInstrument));

        List<HoldingsDTO> holdingsList = new ArrayList<>();

        double totalInvested = 0;
        double currentValue = 0;
        double realizedPnL = 0;
        double unrealizedPnL = 0;

        for (String instrument : grouped.keySet()) {

            List<Transaction> list = grouped.get(instrument);

            int qty = 0;
            double totalCost = 0;
            double realized = 0;

            for (Transaction t : list) {

                if (t.getType().equalsIgnoreCase("BUY")) {
                    totalCost += t.getPrice() * t.getQuantity();
                    qty += t.getQuantity();
                }
                else if (t.getType().equalsIgnoreCase("SELL")) {
                    double avg = qty > 0 ? totalCost / qty : 0;
                    realized += (t.getPrice() - avg) * t.getQuantity();

                    qty -= t.getQuantity();
                    totalCost -= avg * t.getQuantity();
                }
            }

            double avgPrice = qty > 0 ? totalCost / qty : 0;

            // Assume market price = last traded price
            double currentMarketPrice = list.get(list.size() - 1).getPrice();

            double investedAmount = avgPrice * qty;
            double currVal = currentMarketPrice * qty;
            double unReal = currVal - investedAmount;

            // accumulate totals
            totalInvested += investedAmount;
            currentValue += currVal;
            realizedPnL += realized;
            unrealizedPnL += unReal;

            HoldingsDTO dto = new HoldingsDTO();
            dto.setInstrument(instrument);
            dto.setQuantity(qty);
            dto.setAveragePrice(avgPrice);
            dto.setCurrentMarketPrice(currentMarketPrice);
            dto.setInvestedAmount(investedAmount);
            dto.setCurrentValue(currVal);
            dto.setUnrealizedPnL(unReal);

            holdingsList.add(dto);
        }

        PortfolioDTO portfolio = new PortfolioDTO();
        portfolio.setTotalInvested(totalInvested);
        portfolio.setCurrentValue(currentValue);
        portfolio.setRealizedPnL(realizedPnL);
        portfolio.setUnrealizedPnL(unrealizedPnL);
        portfolio.setTotalPnL(realizedPnL + unrealizedPnL);
        portfolio.setHoldings(holdingsList);

        return portfolio;
    }

    @Override
    public List<HoldingsDTO> getHoldings() {
        return getPortfolioSummary().getHoldings();
    }

    @Override
    public Map<String, Double> getBestAndWorstPerforming() {

        List<HoldingsDTO> holdings = getHoldings();

        if (holdings.isEmpty()) return Map.of();

        HoldingsDTO best = Collections.max(holdings, Comparator.comparing(HoldingsDTO::getUnrealizedPnL));
        HoldingsDTO worst = Collections.min(holdings, Comparator.comparing(HoldingsDTO::getUnrealizedPnL));

        return Map.of(
                "best", best.getUnrealizedPnL(),
                "worst", worst.getUnrealizedPnL()
        );
    }
}

