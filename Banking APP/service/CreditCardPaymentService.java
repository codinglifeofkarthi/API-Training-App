package com.example.banking.service;

import com.example.banking.dto.CreditCardPaymentDTO;
import java.util.List;

public interface CreditCardPaymentService {
    CreditCardPaymentDTO create(CreditCardPaymentDTO dto);
    CreditCardPaymentDTO getById(Long id);
    List<CreditCardPaymentDTO> getAll();
    CreditCardPaymentDTO update(Long id, CreditCardPaymentDTO dto);
    void delete(Long id);
}
