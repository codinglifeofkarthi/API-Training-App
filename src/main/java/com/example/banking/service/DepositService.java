package com.example.banking.service;

import com.example.banking.dto.DepositDTO;
import java.util.List;

public interface DepositService {
    DepositDTO create(DepositDTO dto);
    DepositDTO getById(Long id);
    List<DepositDTO> getAll();
    DepositDTO update(Long id, DepositDTO dto);
    void delete(Long id);
}
