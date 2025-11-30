package com.trading_pnl_backend.trading_pnl_backend.service;

import com.trading_pnl_backend.trading_pnl_backend.model.Transaction;
import com.trading_pnl_backend.trading_pnl_backend.payload.TransactionDTO;
import com.trading_pnl_backend.trading_pnl_backend.payload.TransactionResponse;

import java.util.List;

public interface TransactionService {

    TransactionDTO createTransaction(TransactionDTO transaction);

    TransactionResponse getAllTransactions(Integer pageNumber, Integer pageSize,String sortBy, String orderBy);
    TransactionResponse getTransactionById(Long id);


    TransactionDTO deleteTransaction(Long id);
}
