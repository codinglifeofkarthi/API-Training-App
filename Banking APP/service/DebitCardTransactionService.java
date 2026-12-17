package com.example.banking.service;

import com.example.banking.dto.DebitCardTransactionDTO;
import java.util.List;

public interface DebitCardTransactionService {
    DebitCardTransactionDTO create(DebitCardTransactionDTO dto);
    DebitCardTransactionDTO getById(Long id);
    List<DebitCardTransactionDTO> getAll();
    DebitCardTransactionDTO update(Long id, DebitCardTransactionDTO dto);
    void delete(Long id);
}
