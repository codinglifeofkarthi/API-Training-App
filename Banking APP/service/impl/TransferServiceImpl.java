package com.example.banking.service.impl;

import com.example.banking.dto.TransferDTO;
import com.example.banking.entity.Account;
import com.example.banking.entity.Transfer;
import com.example.banking.exception.ResourceNotFoundException;
import com.example.banking.repository.AccountRepository;
import com.example.banking.repository.TransferRepository;
import com.example.banking.service.TransferService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TransferServiceImpl implements TransferService {

    @Autowired
    private TransferRepository transferRepository;

    @Autowired
    private AccountRepository accountRepository;

    private TransferDTO toDTO(Transfer transfer) {
        TransferDTO dto = new TransferDTO();
        dto.setId(transfer.getId());
        dto.setFromAccountId(transfer.getFromAccountId());
        dto.setToAccountId(transfer.getToAccountId());
        dto.setAmount(transfer.getAmount());
        dto.setTransferDate(transfer.getTransferDate());
        dto.setDescription(transfer.getDescription());
        return dto;
    }

    private Transfer toEntity(TransferDTO dto) {
        Transfer transfer = new Transfer();
        transfer.setFromAccountId(dto.getFromAccountId());
        transfer.setToAccountId(dto.getToAccountId());
        transfer.setAmount(dto.getAmount());
        transfer.setTransferDate(dto.getTransferDate() != null ? dto.getTransferDate() : LocalDate.now());
        transfer.setDescription(dto.getDescription());
        return transfer;
    }

    @Override
    public TransferDTO create(TransferDTO dto) {
        // Validate accounts
        Account from = accountRepository.findById(dto.getFromAccountId())
                .orElseThrow(() -> new ResourceNotFoundException("From account not found"));

        Account to = accountRepository.findById(dto.getToAccountId())
                .orElseThrow(() -> new ResourceNotFoundException("To account not found"));

        // Business logic (optional): you can deduct amount from `from` and add to `to` here.

        Transfer transfer = transferRepository.save(toEntity(dto));
        return toDTO(transfer);
    }

    @Override
    public TransferDTO getById(Long id) {
        Transfer transfer = transferRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Transfer not found with id: " + id));
        return toDTO(transfer);
    }

    @Override
    public List<TransferDTO> getAll() {
        return transferRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public TransferDTO update(Long id, TransferDTO dto) {
        Transfer transfer = transferRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Transfer not found with id: " + id));

        transfer.setFromAccountId(dto.getFromAccountId());
        transfer.setToAccountId(dto.getToAccountId());
        transfer.setAmount(dto.getAmount());
        transfer.setTransferDate(dto.getTransferDate() != null ? dto.getTransferDate() : LocalDate.now());
        transfer.setDescription(dto.getDescription());

        return toDTO(transferRepository.save(transfer));
    }

    @Override
    public void delete(Long id) {
        transferRepository.deleteById(id);
    }
}
