package com.example.banking.entity;

import java.time.LocalDate;

import jakarta.persistence.*;

@Entity
@Table(name = "deposits")
public class Deposit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long customerId;

    private String depositNumber;

    private int amount;

    private int tenure;

    private String depositType;
    
    private LocalDate maturityDate;
    
    private int interestRate;

    // Constructors
    public Deposit() {
    }
    
    

	public Deposit(Long customerId, String depositNumber, int amount, int tenure, String depositType,
			LocalDate maturityDate, int interestRate) {
		super();
		this.customerId = customerId;
		this.depositNumber = depositNumber;
		this.amount = amount;
		this.tenure = tenure;
		this.depositType = depositType;
		this.maturityDate = maturityDate;
		this.interestRate = interestRate;
	}



	// Getters and Setters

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

    public String getDepositNumber() {
        return depositNumber;
    }

    public void setDepositNumber(String depositNumber) {
        this.depositNumber = depositNumber;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    
    public String getDepositType() {
        return depositType;
    }

    public void setDepositType(String depositType) {
        this.depositType = depositType;
    }



	public int getTenure() {
		return tenure;
	}



	public void setTenure(int tenure) {
		this.tenure = tenure;
	}



	public LocalDate getMaturityDate() {
		return maturityDate;
	}



	public void setMaturityDate(LocalDate maturityDate) {
		this.maturityDate = maturityDate;
	}



	public int getInterestRate() {
		return interestRate;
	}



	public void setInterestRate(int interestRate) {
		this.interestRate = interestRate;
	}
    
    
}
