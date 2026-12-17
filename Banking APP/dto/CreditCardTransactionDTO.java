package com.example.banking.dto;

import java.time.LocalDate;

public class CreditCardTransactionDTO {

    private Long id;
    private Long customerId;
    private String cardNumber;
    private double amount;
    private String description;
    private String merchant;
    private LocalDate txnDate;

    public CreditCardTransactionDTO() {}

    
    // Getters and Setters

    public CreditCardTransactionDTO(Long id, Long customerId, String cardNumber, double amount, String description,
			String merchant, LocalDate txnDate) {
		super();
		this.id = id;
		this.customerId = customerId;
		this.cardNumber = cardNumber;
		this.amount = amount;
		this.description = description;
		this.merchant = merchant;
		this.txnDate = txnDate;
	}



	public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }


	public String getMerchant() {
		return merchant;
	}


	public void setMerchant(String merchant) {
		this.merchant = merchant;
	}


	public LocalDate getTxnDate() {
		return txnDate;
	}


	public void setTxnDate(LocalDate txnDate) {
		this.txnDate = txnDate;
	}
    
    
}
