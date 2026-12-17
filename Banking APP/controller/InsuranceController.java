package com.example.banking.controller;

import com.example.banking.dto.InsuranceDTO;
import com.example.banking.service.InsuranceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/insurances")
public class InsuranceController {

    @Autowired
    private InsuranceService service;

    @PostMapping
    public InsuranceDTO create(@RequestBody InsuranceDTO dto) {
        return service.create(dto);
    }

    @GetMapping("/{id}")
    public InsuranceDTO get(@PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping
    public List<InsuranceDTO> getAll() {
        return service.getAll();
    }

    @PutMapping("/{id}")
    public InsuranceDTO update(@PathVariable Long id, @RequestBody InsuranceDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
