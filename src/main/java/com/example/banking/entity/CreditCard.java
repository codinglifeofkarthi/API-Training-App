package com.example.banking.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "credit_cards")
public class CreditCard {
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private Long accountId;
	    private String cardNumber;
	    private String cardHolderName;
	    private String expiryDate;
	    private double creditLimit;
	    private double balance;
	    private Long customerId;
	    private String cvv;

	    // ✅ Required constructor for .save(...)
	    
	    
	    

	    // ✅ No-arg constructor (REQUIRED by JPA)
	    public CreditCard() {
	    }

		public CreditCard(Long id, Long accountId, String cardNumber, String cardHolderName, String expiryDate,
				double creditLimit, double balance, Long customerId,String cvv) {
			super();
			this.id = id;
			this.accountId = accountId;
			this.cardNumber = cardNumber;
			this.cardHolderName = cardHolderName;
			this.expiryDate = expiryDate;
			this.creditLimit = creditLimit;
			this.balance = balance;
			this.customerId = customerId;
			this.cvv=cvv;
		}

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public Long getAccountId() {
			return accountId;
		}

		public void setAccountId(Long accountId) {
			this.accountId = accountId;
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

		public double getCreditLimit() {
			return creditLimit;
		}

		public void setCreditLimit(double creditLimit) {
			this.creditLimit = creditLimit;
		}

		public double getBalance() {
			return balance;
		}

		public void setBalance(double balance) {
			this.balance = balance;
		}

		public Long getCustomerId() {
			return customerId;
		}

		public void setCustomerId(Long customerId) {
			this.customerId = customerId;
		}

		public String getCvv() {
			return cvv;
		}

		public void setCvv(String cvv) {
			this.cvv = cvv;
		}
		

	    // ✅ Add getters and setters for all fields
	    
	}
