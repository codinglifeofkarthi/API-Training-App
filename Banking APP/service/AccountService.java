package com.example.banking.service;

import com.example.banking.dto.AccountDTO;
import java.util.List;

public interface AccountService {
    AccountDTO createAccount(AccountDTO dto);
    AccountDTO getAccountById(Long id);
    List<AccountDTO> getAllAccounts();
    AccountDTO updatePassword(Long id, String newPassword);
    AccountDTO updateAddress(Long id, String newAddress);
    AccountDTO requestPassbook(Long id);
    AccountDTO toggleMobileBanking(Long id);
    AccountDTO update (Long id, AccountDTO dto);
    void delete (Long id);
    String getBalance(String AccountNumber);
}
