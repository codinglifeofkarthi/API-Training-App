package com.example.banking.controller;

import com.example.banking.dto.AccountDTO;
import com.example.banking.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    @Autowired
    private AccountService accountService;

    @PostMapping
    public AccountDTO create(@RequestBody AccountDTO dto) {
        return accountService.createAccount(dto);
    }

    @GetMapping("/{id}")
    public AccountDTO getById(@PathVariable Long id) {
        return accountService.getAccountById(id);
    }

    @GetMapping
    public List<AccountDTO> getAll() {
        return accountService.getAllAccounts();
    }

    @PutMapping("/{id}/password")
    public AccountDTO updatePassword(@PathVariable Long id, @RequestParam String password) {
        return accountService.updatePassword(id, password);
    }

    @PutMapping("/{id}/address")
    public AccountDTO updateAddress(@PathVariable Long id, @RequestParam String address) {
        return accountService.updateAddress(id, address);
    }

    @PutMapping("/{id}/passbook")
    public AccountDTO requestPassbook(@PathVariable Long id) {
        return accountService.requestPassbook(id);
    }

    @PutMapping("/{id}/mobile-banking")
    public AccountDTO toggleMobileBanking(@PathVariable Long id) {
        return accountService.toggleMobileBanking(id);
    }
    
    @PutMapping("/{id}")
    public AccountDTO updateAccount (@PathVariable Long id, @RequestBody AccountDTO dto) {
    	return accountService.update(id, dto);
    }
    
    @DeleteMapping("/{id}")
    public void deleteAccount(@PathVariable Long id) {
    	accountService.delete(id);
    }
    
    @GetMapping("/getbalance/{customerId}")
    public ResponseEntity<?> getbalance(@PathVariable String customerId){
    	try {
    		String balance=accountService.getBalance(customerId);
    		return ResponseEntity.ok(balance);
    	}catch(Exception ex) {
    		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Internal server error :" + ex.getMessage()); 
    	}
    }
}
