package com.example.banking.service;

import com.example.banking.dto.CreditCardTransactionDTO;
import java.util.List;

public interface CreditCardTransactionService {
    CreditCardTransactionDTO create(CreditCardTransactionDTO dto);
    CreditCardTransactionDTO getById(Long id);
    List<CreditCardTransactionDTO> getAll();
    CreditCardTransactionDTO update(Long id, CreditCardTransactionDTO dto);
    void delete(Long id);
}
