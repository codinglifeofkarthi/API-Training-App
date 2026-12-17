package com.example.banking.controller;

import com.example.banking.dto.LoanDTO;
import com.example.banking.service.LoanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/loans")
public class LoanController {

    @Autowired
    private LoanService service;

    @PostMapping
    public LoanDTO create(@RequestBody LoanDTO dto) {
        return service.create(dto);
    }

    @GetMapping("/{id}")
    public LoanDTO get(@PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping
    public List<LoanDTO> getAll() {
        return service.getAll();
    }

    @PutMapping("/{id}")
    public LoanDTO update(@PathVariable Long id, @RequestBody LoanDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
