package com.example.banking.controller;

import com.example.banking.dto.DebitCardDTO;
import com.example.banking.service.DebitCardService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/debitcards")
public class DebitCardController {

    private final DebitCardService debitCardService;

    public DebitCardController(DebitCardService debitCardService) {
        this.debitCardService = debitCardService;
    }

    // Get all debit cards
    @GetMapping
    public ResponseEntity<List<DebitCardDTO>> getAllDebitCards() {
        List<DebitCardDTO> cards = debitCardService.getAllDebitCards();
        return ResponseEntity.ok(cards);
    }

    // Get debit card by ID
    @GetMapping("/{id}")
    public ResponseEntity<DebitCardDTO> getDebitCardById(@PathVariable Long id) {
        DebitCardDTO card = debitCardService.getDebitCardById(id);
        return ResponseEntity.ok(card);
    }

    // Create new debit card
    @PostMapping
    public ResponseEntity<DebitCardDTO> createDebitCard(@RequestBody DebitCardDTO debitCardDTO) {
        DebitCardDTO savedCard = debitCardService.createDebitCard(debitCardDTO);
        return ResponseEntity.ok(savedCard);
    }

    // Update debit card
    @PutMapping("/{id}")
    public ResponseEntity<DebitCardDTO> updateDebitCard(@PathVariable Long id, @RequestBody DebitCardDTO debitCardDTO) {
        DebitCardDTO updatedCard = debitCardService.updateDebitCard(id, debitCardDTO);
        return ResponseEntity.ok(updatedCard);
    }

    // Delete debit card
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDebitCard(@PathVariable Long id) {
        debitCardService.deleteDebitCard(id);
        return ResponseEntity.noContent().build();
    }
}
