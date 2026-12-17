package com.example.banking.repository;

import com.example.banking.entity.DebitCardTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DebitCardTransactionRepository extends JpaRepository<DebitCardTransaction, Long> {

    List<DebitCardTransaction> findByCardNumber(String cardNumber);

    List<DebitCardTransaction> findByCustomerId(Long customerId); // Only if the entity has a customerId field
}
