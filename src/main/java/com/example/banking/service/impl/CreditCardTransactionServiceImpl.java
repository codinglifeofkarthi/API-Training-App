package com.example.banking.service.impl;

import com.example.banking.dto.CreditCardTransactionDTO;
import com.example.banking.entity.CreditCardTransaction;
import com.example.banking.exception.ResourceNotFoundException;
import com.example.banking.repository.CreditCardTransactionRepository;
import com.example.banking.service.CreditCardTransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CreditCardTransactionServiceImpl implements CreditCardTransactionService {

    @Autowired
    private CreditCardTransactionRepository repo;

    private CreditCardTransactionDTO toDTO(CreditCardTransaction entity) {
        CreditCardTransactionDTO dto = new CreditCardTransactionDTO();
        dto.setId(entity.getId());
        dto.setDescription(entity.getDescription());
        dto.setAmount(entity.getAmount());
        dto.setCardNumber(entity.getCardNumber());
        dto.setCustomerId(entity.getCustomerId());
        dto.setMerchant(entity.getMerchant());
        dto.setTxnDate(entity.getTxnDate());
        return dto;
    }

    private CreditCardTransaction toEntity(CreditCardTransactionDTO dto) {
        CreditCardTransaction entity = new CreditCardTransaction();
        entity.setDescription(dto.getDescription());
        entity.setAmount(dto.getAmount());
        entity.setCardNumber(dto.getCardNumber());
        entity.setMerchant(dto.getMerchant());
        entity.setTxnDate(dto.getTxnDate());
        entity.setCustomerId(dto.getCustomerId());
        return entity;
    }

    @Override
    public CreditCardTransactionDTO create(CreditCardTransactionDTO dto) {
        return toDTO(repo.save(toEntity(dto)));
    }

    @Override
    public CreditCardTransactionDTO getById(Long id) {
        return toDTO(repo.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("CreditCardTransaction not found")));
    }

    @Override
    public List<CreditCardTransactionDTO> getAll() {
        return repo.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public CreditCardTransactionDTO update(Long id, CreditCardTransactionDTO dto) {
        CreditCardTransaction entity = repo.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("CreditCardTransaction not found"));
        entity.setDescription(dto.getDescription());
        entity.setAmount(dto.getAmount());
        entity.setCardNumber(dto.getCardNumber());
        entity.setMerchant(dto.getMerchant());
        entity.setTxnDate(dto.getTxnDate());
        return toDTO(repo.save(entity));
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
