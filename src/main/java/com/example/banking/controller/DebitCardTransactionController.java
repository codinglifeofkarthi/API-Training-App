package com.example.banking.controller;

import com.example.banking.dto.DebitCardTransactionDTO;
import com.example.banking.service.DebitCardTransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/debitcardtransactions")
public class DebitCardTransactionController {

    @Autowired
    private DebitCardTransactionService service;

    @PostMapping
    public DebitCardTransactionDTO create(@RequestBody DebitCardTransactionDTO dto) {
        return service.create(dto);
    }

    @GetMapping("/{id}")
    public DebitCardTransactionDTO get(@PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping
    public List<DebitCardTransactionDTO> getAll() {
        return service.getAll();
    }

    @PutMapping("/{id}")
    public DebitCardTransactionDTO update(@PathVariable Long id, @RequestBody DebitCardTransactionDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
