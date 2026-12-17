package com.example.banking.service.impl;

import com.example.banking.dto.DebitCardTransactionDTO;
import com.example.banking.entity.DebitCardTransaction;
import com.example.banking.exception.ResourceNotFoundException;
import com.example.banking.repository.DebitCardTransactionRepository;
import com.example.banking.service.DebitCardTransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DebitCardTransactionServiceImpl implements DebitCardTransactionService {

    @Autowired
    private DebitCardTransactionRepository repo;

    private DebitCardTransactionDTO toDTO(DebitCardTransaction entity) {
        DebitCardTransactionDTO dto = new DebitCardTransactionDTO();
        dto.setId(entity.getId());
        dto.setDescription(entity.getDescription());
        dto.setAmount(entity.getAmount());
        dto.setCustomerId(entity.getCustomerId());
        dto.setMerchant(entity.getMerchant());
        dto.setTxnDate(entity.getTxnDate());
        dto.setCardNumber(entity.getCardNumber());
        return dto;
    }

    private DebitCardTransaction toEntity(DebitCardTransactionDTO dto) {
        DebitCardTransaction entity = new DebitCardTransaction();
        entity.setDescription(dto.getDescription());
        entity.setAmount(dto.getAmount());
        entity.setCustomerId(dto.getCustomerId());
        entity.setMerchant(dto.getMerchant());
        entity.setTxnDate(dto.getTxnDate());
        entity.setCardNumber(dto.getCardNumber());
        return entity;
    }

    @Override
    public DebitCardTransactionDTO create(DebitCardTransactionDTO dto) {
        return toDTO(repo.save(toEntity(dto)));
    }

    @Override
    public DebitCardTransactionDTO getById(Long id) {
        return toDTO(repo.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("DebitCardTransaction not found")));
    }

    @Override
    public List<DebitCardTransactionDTO> getAll() {
        return repo.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public DebitCardTransactionDTO update(Long id, DebitCardTransactionDTO dto) {
        DebitCardTransaction entity = repo.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("DebitCardTransaction not found"));
        entity.setDescription(dto.getDescription());
        entity.setAmount(dto.getAmount());
        entity.setCustomerId(dto.getCustomerId());
        entity.setMerchant(dto.getMerchant());
        entity.setTxnDate(dto.getTxnDate());
        entity.setCardNumber(dto.getCardNumber());
        return toDTO(repo.save(entity));
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
