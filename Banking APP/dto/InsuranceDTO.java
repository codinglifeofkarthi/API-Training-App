package com.example.banking.dto;

import java.time.LocalDate;

public class InsuranceDTO {
    private Long id;
    private Long customerId;
    
    private String policyType;
    private double sumInsured;
    private LocalDate startDate;
    private LocalDate endDate;
    private String premium;
    private String provider;
    

    // Constructors
    public InsuranceDTO() {
    }

    

    public InsuranceDTO(Long id, Long customerId, String policyType, double sumInsured, LocalDate startDate,
			LocalDate endDate, String premium, String provider) {
		super();
		this.id = id;
		this.customerId = customerId;
		this.policyType = policyType;
		this.sumInsured = sumInsured;
		this.startDate = startDate;
		this.endDate = endDate;
		this.premium = premium;
		this.provider = provider;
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



	public String getPolicyType() {
		return policyType;
	}



	public void setPolicyType(String policyType) {
		this.policyType = policyType;
	}



	public double getSumInsured() {
		return sumInsured;
	}



	public void setSumInsured(double sumInsured) {
		this.sumInsured = sumInsured;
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



	public String getPremium() {
		return premium;
	}



	public void setPremium(String premium) {
		this.premium = premium;
	}



	public String getProvider() {
		return provider;
	}



	public void setProvider(String provider) {
		this.provider = provider;
	}

    
}
