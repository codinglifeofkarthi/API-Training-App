package com.example.banking.service.impl;

import com.example.banking.dto.CreditCardPaymentDTO;
import com.example.banking.entity.CreditCardPayment;
import com.example.banking.exception.ResourceNotFoundException;
import com.example.banking.repository.CreditCardPaymentRepository;
import com.example.banking.service.CreditCardPaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CreditCardPaymentServiceImpl implements CreditCardPaymentService {

    @Autowired
    private CreditCardPaymentRepository repo;

    private CreditCardPaymentDTO toDTO(CreditCardPayment entity) {
        CreditCardPaymentDTO dto = new CreditCardPaymentDTO();
        dto.setId(entity.getId());
        dto.setCustomerId(entity.getCustomerId());
        dto.setCardNumber(entity.getCardNumber());
        dto.setAmount(entity.getAmount());
        dto.setPaymentDate(entity.getPaymentDate().toString()); // Convert LocalDate to String
        dto.setDescription(entity.getDescription());
        dto.setPaymentMethod(entity.getPaymentMethod());
        return dto;
    }

    private CreditCardPayment toEntity(CreditCardPaymentDTO dto) {
        CreditCardPayment entity = new CreditCardPayment();
        entity.setCustomerId(dto.getCustomerId());
        entity.setCardNumber(dto.getCardNumber());
        entity.setAmount(dto.getAmount());
        entity.setPaymentDate(LocalDate.parse(dto.getPaymentDate())); // Convert String to LocalDate
        entity.setDescription(dto.getDescription());
        entity.setPaymentMethod(dto.getPaymentMethod());
        return entity;
    }

    @Override
    public CreditCardPaymentDTO create(CreditCardPaymentDTO dto) {
        return toDTO(repo.save(toEntity(dto)));
    }

    @Override
    public CreditCardPaymentDTO getById(Long id) {
        return toDTO(repo.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("CreditCardPayment not found with id: " + id)));
    }

    @Override
    public List<CreditCardPaymentDTO> getAll() {
        return repo.findAll().stream()
            .map(this::toDTO)
            .collect(Collectors.toList());
    }

    @Override
    public CreditCardPaymentDTO update(Long id, CreditCardPaymentDTO dto) {
        CreditCardPayment entity = repo.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("CreditCardPayment not found with id: " + id));
        
        entity.setCustomerId(dto.getCustomerId());
        entity.setCardNumber(dto.getCardNumber());
        entity.setAmount(dto.getAmount());
        entity.setPaymentDate(LocalDate.parse(dto.getPaymentDate()));
        entity.setDescription(dto.getDescription());
        entity.setPaymentMethod(dto.getPaymentMethod());

        return toDTO(repo.save(entity));
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
