package com.example.banking.controller;

import com.example.banking.dto.*;
import com.example.banking.entity.Account;
import com.example.banking.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    @Autowired private AccountRepository accountRepository;
    @Autowired private CreditCardRepository creditCardRepository;
    @Autowired private DebitCardRepository debitCardRepository;
    @Autowired private LoanRepository loanRepository;
    @Autowired private DepositRepository depositRepository;
    @Autowired private InsuranceRepository insuranceRepository;
    @Autowired private TransferRepository transferRepository;
    @Autowired private CreditCardTransactionRepository creditCardTransactionRepository;
    @Autowired private CreditCardPaymentRepository creditCardPaymentRepository;
    @Autowired private DebitCardTransactionRepository debitCardTransactionRepository;

    @GetMapping("/{accountId}")
    public DashboardDTO getCustomerDashboard(@PathVariable Long accountId) {
        DashboardDTO dashboard = new DashboardDTO();

        // Account
        Optional<Account> optionalAccount = accountRepository.findById(accountId);
        optionalAccount.ifPresent(account -> {
            AccountDTO dto = new AccountDTO();
            dto.setId(account.getId());
            dto.setCustomerId(account.getCustomerId());
            dto.setAccountType(account.getAccountType());
            dto.setBalance(account.getBalance());
            dto.setBranch(account.getBranch());
            dto.setIfscCode(account.getIfscCode());
            dto.setPassword(account.getPassword());
            dto.setAddress(account.getAddress());
            dto.setMobileBankingEnabled(account.isMobileBankingEnabled());
            dto.setPassbookRequested(account.isPassbookRequested());
            dashboard.setAccount(dto);
        });

        // Credit Cards
        dashboard.setCreditCards(
        	    creditCardRepository.findByCustomerId(accountId)
        	        .stream()
        	        .map(card -> {
        	            CreditCardDTO dto = new CreditCardDTO();
        	            dto.setId(card.getId());
        	            dto.setCardNumber(card.getCardNumber());
        	            dto.setCardHolderName(card.getCardHolderName());
        	            dto.setAvailableLimit(card.getCreditLimit());
        	            dto.setCreditLimit(card.getCreditLimit());
        	            dto.setExpiryDate(card.getExpiryDate());
        	            dto.setAccountId(card.getAccountId());
        	            return dto;
        	        })
        	        .collect(Collectors.toList())
        	);

        // Debit Cards
        dashboard.setDebitCards(debitCardRepository.findByCustomerId(accountId)
            .stream().map(card -> {
                DebitCardDTO dto = new DebitCardDTO();
                dto.setId(card.getId());
                dto.setCardNumber(card.getCardNumber());
                dto.setCardHolderName(card.getCardHolderName());
                dto.setBalance(card.getBalance());
                dto.setExpiryDate(card.getExpiryDate());
                dto.setCvv(card.getCvv());
                return dto;
            }).collect(Collectors.toList()));

        // Loans
        dashboard.setLoans(
        	    loanRepository.findByCustomerId(accountId)
        	        .stream()
        	        .map(loan -> {
        	            LoanDTO dto = new LoanDTO();
        	            dto.setId(loan.getId());
        	            dto.setLoanType(loan.getLoanType());
        	            dto.setAmount(loan.getAmount());
        	            dto.setTenureYears(loan.getTenureYears());
        	            dto.setInterestRate(loan.getInterestRate());
        	            dto.setStartDate(loan.getStartDate());
        	            dto.setEndDate(loan.getEndDate());
        	            dto.setCustomerId(loan.getCustomerId());
        	            return dto;
        	        })
        	        .collect(Collectors.toList())
        	);

        // Deposits
        dashboard.setDeposits(depositRepository.findByCustomerId(accountId)
        	    .stream().map(dep -> {
        	        DepositDTO dto = new DepositDTO();
        	        dto.setId(dep.getId());
        	        dto.setCustomerId(dep.getCustomerId());
        	        dto.setDepositNumber(dep.getDepositNumber());
        	        dto.setAmount(dep.getAmount());
        	        dto.setDepositType(dep.getDepositType());
        	        dto.setTenur(dep.getTenure());
        	        dto.setMaturityDate(dep.getMaturityDate());
        	        dto.setInterestRate(dep.getInterestRate());
        	        return dto;
        	    }).collect(Collectors.toList()));

        // Insurance
        dashboard.setInsurances(insuranceRepository.findByCustomerId(accountId)
        	    .stream().map(ins -> {
        	        InsuranceDTO dto = new InsuranceDTO();
        	        dto.setId(ins.getId());
        	        dto.setCustomerId(ins.getCustomerId());
        	        dto.setPolicyType(ins.getPolicyType());
        	        dto.setSumInsured(ins.getSumInsured());
        	        dto.setStartDate(ins.getStartDate());
        	        dto.setEndDate(ins.getEndDate());
        	        dto.setPremium(ins.getPremium());
        	        dto.setProvider(ins.getProvider());
        	        return dto;
        	    }).collect(Collectors.toList()));


        // Transfers
        dashboard.setTransfers(
        	    transferRepository.findByFromAccountIdOrToAccountId(accountId, accountId)
        	        .stream()
        	        .map(t -> {
        	            TransferDTO dto = new TransferDTO();
        	            dto.setId(t.getId());
        	            dto.setFromAccountId(t.getFromAccountId());
        	            dto.setToAccountId(t.getToAccountId());
        	            dto.setAmount(t.getAmount());
        	            dto.setDescription(t.getDescription());
        	            dto.setTransferDate(t.getTransferDate());
        	            return dto;
        	        })
        	        .collect(Collectors.toList())
        	);

        // Credit Card Transactions
        dashboard.setCreditCardTransactions(creditCardTransactionRepository.findByCustomerId(accountId)
            .stream().map(tx -> {
                CreditCardTransactionDTO dto = new CreditCardTransactionDTO();
                dto.setId(tx.getId());
                dto.setCardNumber(tx.getCardNumber());
                dto.setAmount(tx.getAmount());
                dto.setDescription(tx.getDescription());
                dto.setCustomerId(tx.getCustomerId());
                dto.setMerchant(tx.getMerchant());
                dto.setTxnDate(tx.getTxnDate());
                return dto;
            }).collect(Collectors.toList()));

        // Credit Card Payments
        dashboard.setCreditCardPayments(creditCardPaymentRepository.findByCustomerId(accountId)
            .stream().map(p -> {
                CreditCardPaymentDTO dto = new CreditCardPaymentDTO();
                dto.setId(p.getId());
                dto.setCardNumber(p.getCardNumber());
                dto.setAmount(p.getAmount());
                dto.setPaymentDate(p.getPaymentDate().toString());
                dto.setCustomerId(p.getCustomerId());
                dto.setDescription(p.getDescription());
                dto.setPaymentMethod(p.getPaymentMethod());
                return dto;
            }).collect(Collectors.toList()));

        // Debit Card Transactions
        dashboard.setDebitCardTransactions(debitCardTransactionRepository.findByCustomerId(accountId)
            .stream().map(tx -> {
                DebitCardTransactionDTO dto = new DebitCardTransactionDTO();
                dto.setId(tx.getId());
                dto.setCardNumber(tx.getCardNumber());
                dto.setAmount(tx.getAmount());
                dto.setDescription(tx.getDescription());
                dto.setCustomerId(tx.getCustomerId());
                dto.setMerchant(tx.getMerchant());
                dto.setTxnDate(tx.getTxnDate());
                return dto;
            }).collect(Collectors.toList()));

        return dashboard;
    }
}
