package com.example.banking.repository;

import com.example.banking.entity.DebitCard;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface DebitCardRepository extends JpaRepository<DebitCard, Long> {
	
	List<DebitCard> findByCustomerId(Long customerId);
}
