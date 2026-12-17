package com.example.banking.service;

import com.example.banking.dto.DebitCardDTO;

import java.util.List;

public interface DebitCardService {

    DebitCardDTO createDebitCard(DebitCardDTO debitCardDTO);

    DebitCardDTO getDebitCardById(Long id);

    List<DebitCardDTO> getAllDebitCards();

    DebitCardDTO updateDebitCard(Long id, DebitCardDTO debitCardDTO);

    void deleteDebitCard(Long id);
}
