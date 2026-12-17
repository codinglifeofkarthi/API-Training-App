package com.example.banking.service;

import com.example.banking.dto.LoanDTO;
import java.util.List;

public interface LoanService {
    LoanDTO create(LoanDTO dto);
    LoanDTO getById(Long id);
    List<LoanDTO> getAll();
    LoanDTO update(Long id, LoanDTO dto);
    void delete(Long id);
}
