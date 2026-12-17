package com.example.banking.service;

import com.example.banking.dto.TransferDTO;
import java.util.List;

public interface TransferService {
    TransferDTO create(TransferDTO dto);
    TransferDTO getById(Long id);
    List<TransferDTO> getAll();
    TransferDTO update(Long id, TransferDTO dto);
    void delete(Long id);
}
