package com.example.banking.entity;

import java.time.LocalDate;

import jakarta.persistence.*;

@Entity
@Table(name = "debit_card_transaction")
public class DebitCardTransaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long customerId;
    private String cardNumber;
    private double amount;
    private String description;
    private String merchant;
    private LocalDate txnDate;

    public DebitCardTransaction() {
    }

    
    


	public DebitCardTransaction(Long customerId, String cardNumber, double amount, String description, String merchant,
			LocalDate txnDate) {
		super();
		this.customerId = customerId;
		this.cardNumber = cardNumber;
		this.amount = amount;
		this.description = description;
		this.merchant = merchant;
		this.txnDate = txnDate;
	}





	// Getters and Setters
    public Long getId() {
        return id;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public double getAmount() {
        return amount;
    }

    public String getDescription() {
        return description;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public void setAmount(double amount) {
        this.amount = amount;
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
