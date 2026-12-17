package com.example.banking.controller;

import com.example.banking.dto.CreditCardPaymentDTO;
import com.example.banking.service.CreditCardPaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/creditcardpayments")
public class CreditCardPaymentController {

    @Autowired
    private CreditCardPaymentService service;

    @PostMapping
    public CreditCardPaymentDTO create(@RequestBody CreditCardPaymentDTO dto) {
        return service.create(dto);
    }

    @GetMapping("/{id}")
    public CreditCardPaymentDTO get(@PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping
    public List<CreditCardPaymentDTO> getAll() {
        return service.getAll();
    }

    @PutMapping("/{id}")
    public CreditCardPaymentDTO update(@PathVariable Long id, @RequestBody CreditCardPaymentDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
