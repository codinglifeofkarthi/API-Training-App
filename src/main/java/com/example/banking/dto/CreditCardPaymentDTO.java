package com.example.banking.dto;

public class CreditCardPaymentDTO {

    private Long id;
    private Long customerId;
    private String cardNumber;
    private double amount;
    private String paymentDate; // Stored as String for flexibility in formatting
    private String description;
    private String paymentMethod;

    public CreditCardPaymentDTO() {
    }

    public CreditCardPaymentDTO(Long id, Long customerId, String cardNumber, double amount, String paymentDate, String description) {
        this.id = id;
        this.customerId = customerId;
        this.cardNumber = cardNumber;
        this.amount = amount;
        this.paymentDate = paymentDate;
        this.description = description;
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

    public String getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(String paymentDate) {
        this.paymentDate = paymentDate;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

	public String getPaymentMethod() {
		return paymentMethod;
	}

	public void setPaymentMethod(String paymentMethod) {
		this.paymentMethod = paymentMethod;
	}
    
    
}
