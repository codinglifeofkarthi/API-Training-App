package com.example.banking.service.impl;

import com.example.banking.dto.AccountDTO;
import com.example.banking.entity.Account;
import com.example.banking.exception.ResourceNotFoundException;
import com.example.banking.repository.AccountRepository;
import com.example.banking.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AccountServiceImpl implements AccountService {

    @Autowired
    private AccountRepository accountRepository;

    private AccountDTO convertToDTO(Account acc) {
        AccountDTO dto = new AccountDTO();
        dto.setId(acc.getId());
        dto.setCustomerId(acc.getCustomerId());
        dto.setAccountType(acc.getAccountType());
        dto.setBalance(acc.getBalance());
        dto.setBranch(acc.getBranch());
        dto.setIfscCode(acc.getIfscCode());
        dto.setPassword(acc.getPassword());
        dto.setAddress(acc.getAddress());
        dto.setMobileBankingEnabled(acc.isMobileBankingEnabled());
        dto.setPassbookRequested(acc.isPassbookRequested());
        return dto;
    }

    @Override
    public AccountDTO createAccount(AccountDTO dto) {
        Account acc = new Account();
        acc.setCustomerId(dto.getCustomerId());
        acc.setAccountType(dto.getAccountType());
        acc.setBalance(dto.getBalance());
        acc.setBranch(dto.getBranch());
        acc.setIfscCode(dto.getIfscCode());
        acc.setPassword(dto.getPassword());
        acc.setAddress(dto.getAddress());
        acc.setMobileBankingEnabled(dto.isMobileBankingEnabled());
        acc.setPassbookRequested(dto.isPassbookRequested());
        return convertToDTO(accountRepository.save(acc));
    }

    @Override
    public AccountDTO getAccountById(Long id) {
        return accountRepository.findById(id).map(this::convertToDTO).orElse(null);
    }

    @Override
    public List<AccountDTO> getAllAccounts() {
        return accountRepository.findAll().stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    @Override
    public AccountDTO updatePassword(Long id, String newPassword) {
        Account acc = accountRepository.findById(id).orElse(null);
        if (acc != null) {
            acc.setPassword(newPassword);
            return convertToDTO(accountRepository.save(acc));
        }
        return null;
    }

    @Override
    public AccountDTO updateAddress(Long id, String newAddress) {
        Account acc = accountRepository.findById(id).orElse(null);
        if (acc != null) {
            acc.setAddress(newAddress);
            return convertToDTO(accountRepository.save(acc));
        }
        return null;
    }

    @Override
    public AccountDTO requestPassbook(Long id) {
        Account acc = accountRepository.findById(id).orElse(null);
        if (acc != null) {
            acc.setPassbookRequested(true);
            return convertToDTO(accountRepository.save(acc));
        }
        return null;
    }

    @Override
    public AccountDTO toggleMobileBanking(Long id) {
        Account acc = accountRepository.findById(id).orElse(null);
        if (acc != null) {
            acc.setMobileBankingEnabled(!acc.isMobileBankingEnabled());
            return convertToDTO(accountRepository.save(acc));
        }
        return null;
    }
    
    public AccountDTO update(Long id,AccountDTO dto){
    	Account acc=accountRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Acc not found"+id));
    	acc.setCustomerId(dto.getCustomerId());
        acc.setAccountType(dto.getAccountType());
        acc.setBalance(dto.getBalance());
        acc.setBranch(dto.getBranch());
        acc.setIfscCode(dto.getIfscCode());
        acc.setPassword(dto.getPassword());
        acc.setAddress(dto.getAddress());
        acc.setMobileBankingEnabled(dto.isMobileBankingEnabled());
        acc.setPassbookRequested(dto.isPassbookRequested());
    	return convertToDTO(accountRepository.saveAndFlush(acc));
    	
    }
    public void delete(Long id) {
    	if(!accountRepository.existsById(id)) {
    		throw new ResourceNotFoundException("account not found with id "+id);
    	}
    	accountRepository.deleteById(id);
    	
    }
    
    public String getBalance(String accNumber) {
    	String Bal=accountRepository.getBalance(accNumber);
    	if(Bal == null) {
    		throw new ResourceNotFoundException("account not found with accNumber "+accNumber);
    	}
    	return Bal;
    }
}
