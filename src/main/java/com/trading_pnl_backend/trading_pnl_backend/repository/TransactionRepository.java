package com.trading_pnl_backend.trading_pnl_backend.repository;


import com.trading_pnl_backend.trading_pnl_backend.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction,Long>  {
        Transaction findById(long categoryId);

    List<Transaction> findByInstrument(String instrument);
}
