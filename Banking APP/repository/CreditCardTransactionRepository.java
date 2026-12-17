package com.example.banking.repository;

import com.example.banking.entity.CreditCardTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CreditCardTransactionRepository extends JpaRepository<CreditCardTransaction, Long> {

    List<CreditCardTransaction> findByCardNumber(String cardNumber);

    List<CreditCardTransaction> findByCustomerId(Long customerId); // Only if your entity has a customerId field
}
