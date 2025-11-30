package com.trading_pnl_backend.trading_pnl_backend.service;


import com.trading_pnl_backend.trading_pnl_backend.model.Transaction;
import com.trading_pnl_backend.trading_pnl_backend.payload.*;
import com.trading_pnl_backend.trading_pnl_backend.repository.TransactionRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class DashboardServiceImpl implements DashboardService {

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private ModelMapper modelMapper;

    // 1️⃣ Overall dashboard summary
    @Override
    public DashboardSummaryDTO getDashboardSummary() {
        List<Transaction> transactions = transactionRepository.findAll();

        double totalPortfolioValue = 0;
        double totalRealizedPnL = 0;
        double totalUnrealizedPnL = 0;

        Map<String, List<Transaction>> byInstrument = transactions.stream()
                .collect(Collectors.groupingBy(Transaction::getInstrument));

        for (String instrument : byInstrument.keySet()) {
            List<Transaction> tList = byInstrument.get(instrument);

            double totalBought = 0;
            int totalQuantity = 0;
            double realizedPnL = 0;

            for (Transaction t : tList) {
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

            double avgPriceRemaining = totalQuantity > 0 ? totalBought / totalQuantity : 0;
            totalPortfolioValue += totalQuantity * avgPriceRemaining;
            totalRealizedPnL += realizedPnL;
            totalUnrealizedPnL += totalQuantity * avgPriceRemaining;
        }

        DashboardSummaryDTO summary = new DashboardSummaryDTO();
        summary.setTotalPortfolioValue(totalPortfolioValue);
        summary.setTotalRealizedPnL(totalRealizedPnL);
        summary.setTotalUnrealizedPnL(totalUnrealizedPnL);
        summary.setTotalTrades(transactions.size());

        return summary;
    }

    // 2️⃣ Daily PnL for last N days
    @Override
    public List<DailyPnLDTO> getDailyPnL() {
        List<Transaction> transactions = transactionRepository.findAll();

        Map<LocalDate, List<Transaction>> byDate = transactions.stream()
                .collect(Collectors.groupingBy(Transaction::getTransactionDate));

        List<DailyPnLDTO> dailyPnLs = new ArrayList<>();

        for (LocalDate date : byDate.keySet()) {
            List<Transaction> tList = byDate.get(date);

            double realizedPnL = 0;
            double unrealizedPnL = 0;
            Map<String, Double> remainingByInstrument = new HashMap<>();

            for (Transaction t : tList) {
                if (t.getType().equalsIgnoreCase("SELL")) {
                    realizedPnL += t.getPrice() * t.getQuantity(); // simple approach
                } else if (t.getType().equalsIgnoreCase("BUY")) {
                    remainingByInstrument.put(
                            t.getInstrument(),
                            remainingByInstrument.getOrDefault(t.getInstrument(), 0.0) + t.getPrice() * t.getQuantity()
                    );
                }
            }

            unrealizedPnL = remainingByInstrument.values().stream().mapToDouble(Double::doubleValue).sum();

            DailyPnLDTO dto = new DailyPnLDTO();
            dto.setDate(date);
            dto.setRealizedPnL(realizedPnL);
            dto.setUnrealizedPnL(unrealizedPnL);
            dailyPnLs.add(dto);
        }

        // Sort by date ascending
        dailyPnLs.sort(Comparator.comparing(DailyPnLDTO::getDate));
        return dailyPnLs;
    }

    // 3️⃣ PnL by Instrument
    @Override
    public List<InstrumentPnLDTO> getPnLByInstrument() {
        List<Transaction> transactions = transactionRepository.findAll();

        Map<String, List<Transaction>> byInstrument = transactions.stream()
                .collect(Collectors.groupingBy(Transaction::getInstrument));

        List<InstrumentPnLDTO> instrumentPnLs = new ArrayList<>();

        for (String instrument : byInstrument.keySet()) {
            List<Transaction> tList = byInstrument.get(instrument);

            double totalBought = 0;
            int totalQuantity = 0;
            double realizedPnL = 0;

            for (Transaction t : tList) {
                if (t.getType().equalsIgnoreCase("BUY")) {
                    totalBought += t.getPrice() * t.getQuantity();
                    totalQuantity += t.getQuantity();
                } else if (t.getType().equalsIgnoreCase("SELL")) {
                    double avgPrice = totalBought / totalQuantity;
                    realizedPnL += (t.getPrice() - avgPrice) * t.getQuantity();
                    totalQuantity -= t.getQuantity();
                    totalBought -= avgPrice * t.getQuantity();
                }
            }

            double avgPriceRemaining = totalQuantity > 0 ? totalBought / totalQuantity : 0;
            InstrumentPnLDTO dto = new InstrumentPnLDTO();
            dto.setInstrument(instrument);
            dto.setRealizedPnL(realizedPnL);
            dto.setUnrealizedPnL(totalQuantity * avgPriceRemaining);
            instrumentPnLs.add(dto);
        }

        return instrumentPnLs;
    }

    // 4️⃣ Portfolio holdings
    @Override
    public List<HoldingsDTO> getPortfolioHoldings() {
        List<Transaction> transactions = transactionRepository.findAll();

        Map<String, List<Transaction>> byInstrument = transactions.stream()
                .collect(Collectors.groupingBy(Transaction::getInstrument));

        List<HoldingsDTO> holdings = new ArrayList<>();

        for (String instrument : byInstrument.keySet()) {
            List<Transaction> tList = byInstrument.get(instrument);

            double totalBought = 0;
            int totalQuantity = 0;

            for (Transaction t : tList) {
                if (t.getType().equalsIgnoreCase("BUY")) {
                    totalBought += t.getPrice() * t.getQuantity();
                    totalQuantity += t.getQuantity();
                } else if (t.getType().equalsIgnoreCase("SELL")) {
                    double avgPrice = totalBought / totalQuantity;
                    totalQuantity -= t.getQuantity();
                    totalBought -= avgPrice * t.getQuantity();
                }
            }

            double avgPriceRemaining = totalQuantity > 0 ? totalBought / totalQuantity : 0;
            HoldingsDTO dto = new HoldingsDTO();
            dto.setInstrument(instrument);
            dto.setQuantity(totalQuantity);
            dto.setAveragePrice(avgPriceRemaining);
            holdings.add(dto);
        }

        return holdings;
    }

    // 5️⃣ Transaction summary
    @Override
    public List<TransactionSummaryDTO> getTransactionSummary() {
        List<Transaction> transactions = transactionRepository.findAll();

        Map<String, List<Transaction>> byInstrument = transactions.stream()
                .collect(Collectors.groupingBy(Transaction::getInstrument));

        List<TransactionSummaryDTO> summaries = new ArrayList<>();

        for (String instrument : byInstrument.keySet()) {
            List<Transaction> tList = byInstrument.get(instrument);

            int totalBuyQty = tList.stream()
                    .filter(t -> t.getType().equalsIgnoreCase("BUY"))
                    .mapToInt(Transaction::getQuantity).sum();

            int totalSellQty = tList.stream()
                    .filter(t -> t.getType().equalsIgnoreCase("SELL"))
                    .mapToInt(Transaction::getQuantity).sum();

            double totalBuyValue = tList.stream()
                    .filter(t -> t.getType().equalsIgnoreCase("BUY"))
                    .mapToDouble(t -> t.getPrice() * t.getQuantity()).sum();

            double totalSellValue = tList.stream()
                    .filter(t -> t.getType().equalsIgnoreCase("SELL"))
                    .mapToDouble(t -> t.getPrice() * t.getQuantity()).sum();

            TransactionSummaryDTO dto = new TransactionSummaryDTO();
            dto.setInstrument(instrument);
            dto.setTotalBuyQuantity(totalBuyQty);
            dto.setTotalSellQuantity(totalSellQty);
            dto.setTotalBuyValue(totalBuyValue);
            dto.setTotalSellValue(totalSellValue);
            summaries.add(dto);
        }

        return summaries;
    }
}
