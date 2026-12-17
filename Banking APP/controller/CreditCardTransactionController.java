package com.example.banking.controller;

import com.example.banking.dto.CreditCardTransactionDTO;
import com.example.banking.service.CreditCardTransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/creditcardtransactions")
public class CreditCardTransactionController {

    @Autowired
    private CreditCardTransactionService service;

    @PostMapping
    public CreditCardTransactionDTO create(@RequestBody CreditCardTransactionDTO dto) {
        return service.create(dto);
    }

    @GetMapping("/{id}")
    public CreditCardTransactionDTO get(@PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping
    public List<CreditCardTransactionDTO> getAll() {
        return service.getAll();
    }

    @PutMapping("/{id}")
    public CreditCardTransactionDTO update(@PathVariable Long id, @RequestBody CreditCardTransactionDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
