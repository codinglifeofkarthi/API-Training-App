package com.example.banking.repository;

import com.example.banking.entity.CreditCardPayment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CreditCardPaymentRepository extends JpaRepository<CreditCardPayment, Long> {

    List<CreditCardPayment> findByCardNumber(String cardNumber);

    List<CreditCardPayment> findByCustomerId(Long customerId); // Optional: only if entity has customerId
}
