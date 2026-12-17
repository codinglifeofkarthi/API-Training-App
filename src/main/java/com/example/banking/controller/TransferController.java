package com.example.banking.controller;

import com.example.banking.dto.TransferDTO;
import com.example.banking.service.TransferService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transfers")
public class TransferController {

    @Autowired
    private TransferService service;

    @PostMapping
    public TransferDTO create(@RequestBody TransferDTO dto) {
        return service.create(dto);
    }

    @GetMapping("/{id}")
    public TransferDTO get(@PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping
    public List<TransferDTO> getAll() {
        return service.getAll();
    }

    @PutMapping("/{id}")
    public TransferDTO update(@PathVariable Long id, @RequestBody TransferDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
