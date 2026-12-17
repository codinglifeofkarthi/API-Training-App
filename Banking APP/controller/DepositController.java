package com.example.banking.controller;

import com.example.banking.dto.DepositDTO;
import com.example.banking.service.DepositService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/deposits")
public class DepositController {

    @Autowired
    private DepositService service;

    @PostMapping
    public DepositDTO create(@RequestBody DepositDTO dto) {
        return service.create(dto);
    }

    @GetMapping("/{id}")
    public DepositDTO get(@PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping
    public List<DepositDTO> getAll() {
        return service.getAll();
    }

    @PutMapping("/{id}")
    public DepositDTO update(@PathVariable Long id, @RequestBody DepositDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
