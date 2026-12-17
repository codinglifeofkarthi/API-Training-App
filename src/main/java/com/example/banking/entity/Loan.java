package com.example.banking.entity;

import java.time.LocalDate;

import jakarta.persistence.*;

@Entity
@Table(name = "loans")
public class Loan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long customerId;

    private String loanType;

    private double amount;

    private int tenureYears;
    
    private double interestRate;
    
    private LocalDate startDate;
    private LocalDate endDate;

    // Constructors
    public Loan() {
    }

    public Loan(Long id, Long customerId, String loanType, double amount, int tenureYears, double interestRate,
			LocalDate startDate, LocalDate endDate) {
		super();
		this.id = id;
		this.customerId = customerId;
		this.loanType = loanType;
		this.amount = amount;
		this.tenureYears = tenureYears;
		this.interestRate = interestRate;
		this.startDate = startDate;
		this.endDate = endDate;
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

    public String getLoanType() {
        return loanType;
    }

    public void setLoanType(String loanType) {
        this.loanType = loanType;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    
    public int getTenureYears() {
        return tenureYears;
    }

    public void setTenureYears(int tenureYears) {
        this.tenureYears = tenureYears;
    }

	public double getInterestRate() {
		return interestRate;
	}

	public void setInterestRate(double interestRate) {
		this.interestRate = interestRate;
	}

	public LocalDate getStartDate() {
		return startDate;
	}

	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}

	public LocalDate getEndDate() {
		return endDate;
	}

	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}
    
    
}
