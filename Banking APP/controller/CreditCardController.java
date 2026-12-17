package com.example.banking.controller;

import com.example.banking.entity.CreditCard;
import com.example.banking.service.CreditCardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/creditcards")
public class CreditCardController {

    @Autowired
    private CreditCardService creditCardService;

    // Create a new credit card
    @PostMapping
    public CreditCard createCreditCard(@RequestBody CreditCard creditCard) {
        return creditCardService.createCreditCard(creditCard);
    }

    // Get all credit cards
    @GetMapping
    public List<CreditCard> getAllCreditCards() {
        return creditCardService.getAllCreditCards();
    }

    // Get credit card by ID
    @GetMapping("/{id}")
    public CreditCard getCreditCardById(@PathVariable Long id) {
        return creditCardService.getCreditCardById(id);
    }

    // Get credit cards by customer ID
    @GetMapping("/customer/{customerId}")
    public List<CreditCard> getCreditCardsByCustomerId(@PathVariable Long customerId) {
        return creditCardService.getCreditCardsByCustomerId(customerId);
    }

    // Get credit cards by account ID
    @GetMapping("/account/{accountId}")
    public List<CreditCard> getCreditCardsByAccountId(@PathVariable Long accountId) {
        return creditCardService.getCreditCardsByAccountId(accountId);
    }

    // Update credit card
    @PutMapping("/{id}")
    public CreditCard updateCreditCard(@PathVariable Long id, @RequestBody CreditCard creditCard) {
        return creditCardService.updateCreditCard(id, creditCard);
    }

    // Delete credit card
    @DeleteMapping("/{id}")
    public void deleteCreditCard(@PathVariable Long id) {
        creditCardService.deleteCreditCard(id);
    }
}

