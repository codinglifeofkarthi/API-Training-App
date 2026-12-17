package com.example.banking.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "credit_card_payments")
public class CreditCardPayment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long customerId;
    private String cardNumber;
    private double amount;
    private LocalDate paymentDate;
    private String description;
    private String paymentMethod;

    public CreditCardPayment() {
    }

	

    public CreditCardPayment(Long customerId, String cardNumber, double amount, LocalDate paymentDate,
			String description, String paymentMethod) {
		super();
		this.customerId = customerId;
		this.cardNumber = cardNumber;
		this.amount = amount;
		this.paymentDate = paymentDate;
		this.description = description;
		this.paymentMethod = paymentMethod;
	}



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

    public LocalDate getPaymentDate() {
        return paymentDate;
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

    public void setPaymentDate(LocalDate paymentDate) {
        this.paymentDate = paymentDate;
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
