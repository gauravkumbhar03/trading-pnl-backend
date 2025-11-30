package com.trading_pnl_backend.trading_pnl_backend.service;

import com.trading_pnl_backend.trading_pnl_backend.exception.ApiException;
import com.trading_pnl_backend.trading_pnl_backend.exception.ResourceNotFoundException;
import com.trading_pnl_backend.trading_pnl_backend.model.Transaction;
import com.trading_pnl_backend.trading_pnl_backend.payload.TransactionDTO;
import com.trading_pnl_backend.trading_pnl_backend.payload.TransactionResponse;
import com.trading_pnl_backend.trading_pnl_backend.repository.TransactionRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class TransactionServiceImpl implements TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;
    @Autowired
    private ModelMapper modelMapper;

    @Override
    public TransactionDTO createTransaction(TransactionDTO transactionDTO) {
        Transaction transaction1 = modelMapper.map(transactionDTO, Transaction.class);

//        Transaction savedTransactionFromDB = transactionRepository.findById(transaction1.getId()).orElseThrow(()-> new ResourceNotFoundException("Transaction not found"));
//
//        if (savedTransactionFromDB != null) {
//            throw new ApiException("Category with name " + savedTransactionFromDB.getId() + " already exists");
//        }


        Transaction savedTransaction = transactionRepository.save(transaction1);

        TransactionDTO transactionDTO1 = modelMapper.map(savedTransaction, TransactionDTO.class);
        return transactionDTO1;
    }

    @Override
    public TransactionResponse getAllTransactions(Integer pageNumb ,Integer pageSize,String sortBy,String sortOrder) {
        Sort sortByAndOrderBy = sortOrder.equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        Pageable pageDetails = PageRequest.of(pageNumb,pageSize,sortByAndOrderBy);
        Page<Transaction> transactionPage = transactionRepository.findAll(pageDetails);
        List<Transaction> transactions = transactionPage.getContent();
        if (transactions.isEmpty()) {
            throw new ApiException("No transactions Create till now");
        }

        List<TransactionDTO> transactionDTOS = transactions.stream().map(
                transaction -> modelMapper.map(transaction, TransactionDTO.class)
        ).toList();

TransactionResponse transactionResponse =new TransactionResponse();
        transactionResponse.setContent(transactionDTOS);
        transactionResponse.setPageSize(transactionPage.getSize());
        transactionResponse.setPageNumber(transactionPage.getNumber());
        transactionResponse.setTotalElements(transactionPage.getTotalElements());
        transactionResponse.setTotalPages(transactionPage.getTotalPages());
        transactionResponse.setSetLastPage(transactionPage.isLast());
        //       categoryResponse.setSortBy(categoryPage.get;
        return transactionResponse;

    }

    @Override
    public TransactionResponse getTransactionById(Long id) {
        Transaction savedTransactionFromDB = transactionRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Transaction not found"));

        TransactionResponse transactionResponse =modelMapper.map(savedTransactionFromDB, TransactionResponse.class);

        transactionResponse.setTransactionContent(savedTransactionFromDB);
          return transactionResponse;


    }


    @Override
    public TransactionDTO deleteTransaction(Long id) {
        return null;
    }
}
