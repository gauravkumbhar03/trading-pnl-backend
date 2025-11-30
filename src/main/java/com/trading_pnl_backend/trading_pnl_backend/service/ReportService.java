package com.trading_pnl_backend.trading_pnl_backend.service;


import com.trading_pnl_backend.trading_pnl_backend.model.Transaction;
import com.trading_pnl_backend.trading_pnl_backend.payload.PnLDTO;
import com.trading_pnl_backend.trading_pnl_backend.repository.TransactionRepository;
import com.opencsv.CSVWriter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.PrintWriter;
import java.util.List;

@Service
public class ReportService {

    @Autowired
    private TransactionRepository transactionRepository;

    // Export transactions as CSV
    public void exportTransactionsCsv(PrintWriter writer) {
        List<Transaction> transactions = transactionRepository.findAll();

        try (CSVWriter csvWriter = new CSVWriter(writer)) {
            // Header
            String[] header = {"ID", "Instrument", "Transaction Date", "Quantity", "Price", "Type"};
            csvWriter.writeNext(header);

            // Data
            for (Transaction t : transactions) {
                String[] line = {
                        t.getId().toString(),
                        t.getInstrument(),
                        t.getTransactionDate().toString(),
                        String.valueOf(t.getQuantity()),
                        String.valueOf(t.getPrice()),
                        t.getType()
                };
                csvWriter.writeNext(line);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

