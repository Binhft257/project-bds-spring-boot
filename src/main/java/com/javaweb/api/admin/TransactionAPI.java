package com.javaweb.api.admin;

import com.javaweb.model.dto.CustomerDTO;
import com.javaweb.model.dto.TransactionDTO;
import com.javaweb.security.utils.SecurityUtils;
import com.javaweb.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transaction")
public class TransactionAPI {
    @Autowired
    private TransactionService transactionService;
    @PostMapping
    public TransactionDTO addOrUpdateTransaction(@RequestBody TransactionDTO transactionDTO) {

        return transactionService.addOrUpdateTransaction(transactionDTO);
    }
    @DeleteMapping
    public List<Long> deleteTransaction(@RequestBody List<Long> id) {
        transactionService.deleteTransaction(id);
        return id;
    }
}
