package com.trading_pnl_backend.trading_pnl_backend.controller;



import com.trading_pnl_backend.trading_pnl_backend.config.AppConstants;
import com.trading_pnl_backend.trading_pnl_backend.model.Transaction;
import com.trading_pnl_backend.trading_pnl_backend.payload.TransactionDTO;
import com.trading_pnl_backend.trading_pnl_backend.payload.TransactionResponse;
import com.trading_pnl_backend.trading_pnl_backend.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    @Autowired
    TransactionService transactionService;

    @PostMapping("/createTransactions")
    public ResponseEntity<String> createCategory(@Valid @RequestBody TransactionDTO transactionDTO) {
        transactionService.createTransaction(transactionDTO);
        return new ResponseEntity<>("Transaction added Successfully", HttpStatus.OK);
    }


    @GetMapping("/getTransactionsById/{id}")
    public ResponseEntity<TransactionResponse> getTransactionById(@PathVariable Long id) {
        TransactionResponse transaction = transactionService.getTransactionById(id);
        return new ResponseEntity<>(transaction,HttpStatus.OK);
    }

    @GetMapping("/getAllTransactions")
    public ResponseEntity<TransactionResponse> getAllCategories(
            @RequestParam (name ="pageNumber" ,defaultValue = AppConstants.PAGE_NUMBER ,required = false) Integer pageNumber,
            @RequestParam(name ="pageSize", defaultValue = AppConstants.PAGE_SIZE, required = false) Integer pageSize,
            @RequestParam(name ="sortBy", defaultValue = AppConstants.SORT_TRANSACTIONS_BY_transactionDate, required = false) String sortBy,
            @RequestParam(name="sortOrder" ,defaultValue =AppConstants.SORT_DIR, required = false)String sortOrder
    ) {
        TransactionResponse transactions = transactionService.getAllTransactions(pageNumber,pageSize,sortBy,sortOrder);
        return new ResponseEntity<>(transactions, HttpStatus.OK);
    }
}