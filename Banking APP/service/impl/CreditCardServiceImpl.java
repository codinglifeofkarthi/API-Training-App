package com.example.banking.service.impl;

import com.example.banking.entity.CreditCard;
import com.example.banking.repository.CreditCardRepository;
import com.example.banking.service.CreditCardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CreditCardServiceImpl implements CreditCardService {

    @Autowired
    private CreditCardRepository creditCardRepository;

    @Override
    public CreditCard createCreditCard(CreditCard creditCard) {
        return creditCardRepository.save(creditCard);
    }

    @Override
    public List<CreditCard> getAllCreditCards() {
        return creditCardRepository.findAll();
    }

    @Override
    public CreditCard getCreditCardById(Long id) {
        Optional<CreditCard> optionalCard = creditCardRepository.findById(id);
        return optionalCard.orElse(null);
    }

    @Override
    public List<CreditCard> getCreditCardsByCustomerId(Long customerId) {
        return creditCardRepository.findByCustomerId(customerId);
    }

    @Override
    public List<CreditCard> getCreditCardsByAccountId(Long accountId) {
        return creditCardRepository.findByAccountId(accountId);
    }

    @Override
    public CreditCard updateCreditCard(Long id, CreditCard updatedCreditCard) {
        Optional<CreditCard> optional = creditCardRepository.findById(id);
        if (optional.isPresent()) {
            CreditCard existing = optional.get();
            existing.setCardNumber(updatedCreditCard.getCardNumber());
            existing.setCardHolderName(updatedCreditCard.getCardHolderName());
            existing.setExpiryDate(updatedCreditCard.getExpiryDate());
            existing.setCvv(updatedCreditCard.getCvv());
            existing.setCreditLimit(updatedCreditCard.getCreditLimit());
            existing.setBalance(updatedCreditCard.getBalance());
            existing.setCustomerId(updatedCreditCard.getCustomerId());
            existing.setAccountId(updatedCreditCard.getAccountId());
            return creditCardRepository.save(existing);
        }
        return null;
    }

    @Override
    public void deleteCreditCard(Long id) {
        creditCardRepository.deleteById(id);
    }
}

