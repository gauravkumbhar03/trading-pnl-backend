package com.trading_pnl_backend.trading_pnl_backend.payload;


import com.trading_pnl_backend.trading_pnl_backend.model.Transaction;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TransactionResponse {

    List<TransactionDTO>content;
     private Transaction transactionContent;
    private  Integer pageNumber;
    private  Integer pageSize;
    private  Long totalElements;
    private  Integer totalPages;
    private  String sortOrder;
    private  String sortBy;
    private  boolean setLastPage;
}
