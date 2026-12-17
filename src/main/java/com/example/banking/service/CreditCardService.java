package com.example.banking.service;

import com.example.banking.entity.CreditCard;

import java.util.List;

public interface CreditCardService {
    CreditCard createCreditCard(CreditCard creditCard);
    List<CreditCard> getAllCreditCards();
    CreditCard getCreditCardById(Long id);
    List<CreditCard> getCreditCardsByCustomerId(Long customerId);
    List<CreditCard> getCreditCardsByAccountId(Long accountId);
    CreditCard updateCreditCard(Long id, CreditCard updatedCreditCard);
    void deleteCreditCard(Long id);
}
