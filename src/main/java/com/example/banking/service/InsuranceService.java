package com.example.banking.service;

import com.example.banking.dto.InsuranceDTO;
import java.util.List;

public interface InsuranceService {
    InsuranceDTO create(InsuranceDTO dto);
    InsuranceDTO getById(Long id);
    List<InsuranceDTO> getAll();
    InsuranceDTO update(Long id, InsuranceDTO dto);
    void delete(Long id);
}
