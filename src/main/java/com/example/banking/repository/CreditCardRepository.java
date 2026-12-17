package com.example.banking.repository;

import com.example.banking.entity.CreditCard;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CreditCardRepository extends JpaRepository<CreditCard, Long> {
    
    CreditCard findByCardNumber(String cardNumber);
    
    List<CreditCard> findByCustomerId(Long customerId); // Only if your entity has a 'customerId' field
    
    List<CreditCard> findByAccountId(Long accountId);
}

