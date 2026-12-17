package com.example.banking.service.impl;

import com.example.banking.dto.DepositDTO;
import com.example.banking.entity.Deposit;
import com.example.banking.exception.ResourceNotFoundException;
import com.example.banking.repository.DepositRepository;
import com.example.banking.service.DepositService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DepositServiceImpl implements DepositService {

    @Autowired
    private DepositRepository depositRepository;

    private DepositDTO toDTO(Deposit deposit) {
        DepositDTO dto = new DepositDTO();
        dto.setId(deposit.getId());
        dto.setCustomerId(deposit.getCustomerId());
        dto.setDepositNumber(deposit.getDepositNumber());
        dto.setAmount(deposit.getAmount());
        dto.setDepositType(deposit.getDepositType());
        dto.setTenur(deposit.getTenure());
        dto.setMaturityDate(deposit.getMaturityDate());
        dto.setInterestRate(deposit.getInterestRate());
        return dto;
    }

    private Deposit toEntity(DepositDTO dto) {
        Deposit deposit = new Deposit();
        deposit.setCustomerId(dto.getCustomerId());
        deposit.setDepositNumber(dto.getDepositNumber());
        deposit.setAmount(dto.getAmount());
        deposit.setTenure(dto.getTenur());
        deposit.setMaturityDate(dto.getMaturityDate());
        deposit.setInterestRate(dto.getInterestRate());
        deposit.setDepositType(dto.getDepositType());
        return deposit;
    }

    @Override
    public DepositDTO create(DepositDTO dto) {
        return toDTO(depositRepository.save(toEntity(dto)));
    }

    @Override
    public DepositDTO getById(Long id) {
        return toDTO(depositRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Deposit not found")));
    }

    @Override
    public List<DepositDTO> getAll() {
        return depositRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public DepositDTO update(Long id, DepositDTO dto) {
        Deposit existing = depositRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Deposit not found"));
        existing.setDepositNumber(dto.getDepositNumber());
        existing.setAmount(dto.getAmount());
        existing.setCustomerId(dto.getCustomerId());
        existing.setDepositType(dto.getDepositType());
        existing.setMaturityDate(dto.getMaturityDate());
        existing.setInterestRate(dto.getInterestRate());
        existing.setTenure(dto.getTenur());
        return toDTO(depositRepository.save(existing));
    }

    @Override
    public void delete(Long id) {
        depositRepository.deleteById(id);
    }
}
