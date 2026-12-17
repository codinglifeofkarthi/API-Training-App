package com.example.banking.dto;

import java.util.List;

public class DashboardDTO {
    private AccountDTO account;
    private List<CreditCardDTO> creditCards;
    private List<DebitCardDTO> debitCards;
    private List<LoanDTO> loans;
    private List<DepositDTO> deposits;
    private List<InsuranceDTO> insurances;
    private List<TransferDTO> transfers;
    private List<CreditCardTransactionDTO> creditCardTransactions;
    private List<CreditCardPaymentDTO> creditCardPayments;
    private List<DebitCardTransactionDTO> debitCardTransactions;

    public AccountDTO getAccount() { return account; }
    public void setAccount(AccountDTO account) { this.account = account; }

    public List<CreditCardDTO> getCreditCards() { return creditCards; }
    public void setCreditCards(List<CreditCardDTO> creditCards) { this.creditCards = creditCards; }

    public List<DebitCardDTO> getDebitCards() { return debitCards; }
    public void setDebitCards(List<DebitCardDTO> debitCards) { this.debitCards = debitCards; }

    public List<LoanDTO> getLoans() { return loans; }
    public void setLoans(List<LoanDTO> loans) { this.loans = loans; }

    public List<DepositDTO> getDeposits() { return deposits; }
    public void setDeposits(List<DepositDTO> deposits) { this.deposits = deposits; }

    public List<InsuranceDTO> getInsurances() { return insurances; }
    public void setInsurances(List<InsuranceDTO> insurances) { this.insurances = insurances; }

    public List<TransferDTO> getTransfers() { return transfers; }
    public void setTransfers(List<TransferDTO> transfers) { this.transfers = transfers; }

    public List<CreditCardTransactionDTO> getCreditCardTransactions() { return creditCardTransactions; }
    public void setCreditCardTransactions(List<CreditCardTransactionDTO> creditCardTransactions) { this.creditCardTransactions = creditCardTransactions; }

    public List<CreditCardPaymentDTO> getCreditCardPayments() { return creditCardPayments; }
    public void setCreditCardPayments(List<CreditCardPaymentDTO> creditCardPayments) { this.creditCardPayments = creditCardPayments; }

    public List<DebitCardTransactionDTO> getDebitCardTransactions() { return debitCardTransactions; }
    public void setDebitCardTransactions(List<DebitCardTransactionDTO> debitCardTransactions) { this.debitCardTransactions = debitCardTransactions; }
}
