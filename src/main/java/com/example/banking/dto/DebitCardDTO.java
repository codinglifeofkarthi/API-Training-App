package com.example.banking.dto;

public class DebitCardDTO {

    private Long id;
    private Long accountId;
    private String cardNumber;
    private String cardHolderName;
    private String expiryDate;
    private int balance;
    private int cvv;

    // ✅ Constructors
    public DebitCardDTO() {}

    
    public DebitCardDTO(Long id, Long accountId, String cardNumber, String cardHolderName, String expiryDate,
			int balance, int cvv) {
		super();
		this.id = id;
		this.accountId = accountId;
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
