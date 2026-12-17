package com.example.banking.service.impl;

import com.example.banking.dto.DebitCardDTO;
import com.example.banking.entity.DebitCard;
import com.example.banking.repository.DebitCardRepository;
import com.example.banking.service.DebitCardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DebitCardServiceImpl implements DebitCardService {

    @Autowired
    private DebitCardRepository debitCardRepository;

    private DebitCardDTO convertToDTO(DebitCard debitCard) {
        return new DebitCardDTO(
                debitCard.getId(),
                debitCard.getAccountId(),
                debitCard.getCardNumber(),
                debitCard.getCardHolderName(),
                debitCard.getExpiryDate(),
                debitCard.getBalance(),
                debitCard.getCvv()
        );
    }

    private DebitCard convertToEntity(DebitCardDTO dto) {
        return new DebitCard(
                dto.getId(),
                dto.getAccountId(),
                dto.getCardNumber(),
                dto.getCardHolderName(),
                dto.getExpiryDate(),
                dto.getBalance(),
                dto.getCvv()
        );
    }

    @Override
    public DebitCardDTO createDebitCard(DebitCardDTO dto) {
        DebitCard saved = debitCardRepository.save(convertToEntity(dto));
        return convertToDTO(saved);
    }

    @Override
    public DebitCardDTO getDebitCardById(Long id) {
        DebitCard debitCard = debitCardRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Debit card not found with ID: " + id));
        return convertToDTO(debitCard);
    }

    @Override
    public List<DebitCardDTO> getAllDebitCards() {
        return debitCardRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public DebitCardDTO updateDebitCard(Long id, DebitCardDTO dto) {
        DebitCard existing = debitCardRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Debit card not found with ID: " + id));

        existing.setAccountId(dto.getAccountId());
        existing.setCardNumber(dto.getCardNumber());
        existing.setCardHolderName(dto.getCardHolderName());
        existing.setExpiryDate(dto.getExpiryDate());
        existing.setBalance(dto.getBalance());

        DebitCard updated = debitCardRepository.save(existing);
        return convertToDTO(updated);
    }

    @Override
    public void deleteDebitCard(Long id) {
        if (!debitCardRepository.existsById(id)) {
            throw new RuntimeException("Debit card not found with ID: " + id);
        }
        debitCardRepository.deleteById(id);
    }
}
