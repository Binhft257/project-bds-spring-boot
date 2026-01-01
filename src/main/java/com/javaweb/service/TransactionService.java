package com.javaweb.service;

import com.javaweb.model.dto.TransactionDTO;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

public interface TransactionService {
    List<TransactionDTO> findTransactionByCode(Long customerId, String code);
    TransactionDTO addOrUpdateTransaction( TransactionDTO transactionDTO);
    void deleteTransaction(List<Long> id);
}
