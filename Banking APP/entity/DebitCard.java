package com.example.banking.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "debit_cards")
public class DebitCard {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "customer_id")
    private Long customerId;

    @Column(unique = true, nullable = false)
    private String cardNumber;

    private String cardHolderName;

    private String expiryDate;

    private int balance;
    
    private int cvv;

    @ManyToOne
    @JoinColumn(name = "account_id")
    private Account account;
    
    // ✅ Required all-args constructor (used in DataLoader)
    

    // ✅ No-args constructor for JPA
    public DebitCard() {}

    public DebitCard(Long id, Long customerId, String cardNumber, String cardHolderName, String expiryDate, int balance,
			int cvv) {
		super();
		this.id = id;
		this.customerId = customerId;
		this.cardNumber = cardNumber;
		this.cardHolderName = cardHolderName;
		this.expiryDate = expiryDate;
		this.balance = balance;
		this.cvv = cvv;
	}

	// ✅ Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getAccountId() {
        return customerId;
    }

    public void setAccountId(Long accountId) {
        this.customerId = accountId;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public String getCardHolderName() {
        return cardHolderName;
    }

    public void setCardHolderName(String cardHolderName) {
        this.cardHolderName = cardHolderName;
    }

    public String getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(String expiryDate) {
        this.expiryDate = expiryDate;
    }

    public int getBalance() {
        return balance;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }

	public int getCvv() {
		return cvv;
	}

	public void setCvv(int cvv) {
		this.cvv = cvv;
	}
    
    
}
