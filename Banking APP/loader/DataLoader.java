package com.example.banking.loader;

import com.example.banking.entity.*;
import com.example.banking.repository.*;

import java.time.LocalDate;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.example.banking.repository.TransferRepository;

@Configuration
public class DataLoader {

    @Bean
    public CommandLineRunner loadData(
            AccountRepository accountRepository,
            CreditCardRepository creditCardRepository,
            DebitCardRepository debitCardRepository,
            CreditCardTransactionRepository creditCardTransactionRepository,
            CreditCardPaymentRepository creditCardPaymentRepository,
            DebitCardTransactionRepository debitCardTransactionRepository,
            LoanRepository loanRepository,
            DepositRepository depositRepository,
            InsuranceRepository insuranceRepository,
            TransferRepository transferRepository,
            UserRepository userRepository,
            PasswordEncoder passwordEncoder
    ) {
        return args -> {
        	
        	
        	userRepository.save(new User(null, "admin", passwordEncoder.encode("admin123"), "ADMIN"));
        	userRepository.save(new User(null, "karthick", passwordEncoder.encode("admin123"), "ADMIN"));
            userRepository.save(new User(null, "user1", passwordEncoder.encode("user123"), "USER"));
            userRepository.save(new User(null, "manager", passwordEncoder.encode("manager123"), "MANAGER"));
            
            
            // Accounts
        	Account acc1 = new Account(null, 1001L, "SAVINGS", 50000.0,
                    "Main Branch", "IFSC0001", "123 Main St",
                    "pass123", true, false);

            Account acc2 = new Account(null, 1002L, "CURRENT", 150000.0,
                    "North Branch", "IFSC0002", "456 Elm St",
                    "secure456", false, true);

            Account acc3 = new Account(null, 1003L, "SAVINGS", 75000.0,
                    "West Branch", "IFSC0003", "789 Oak Ave",
                    "mike789", true, true);

            Account acc4 = new Account(null, 1004L, "CURRENT", 300000.0,
                    "East Branch", "IFSC0004", "321 Pine St",
                    "emilypass", false, false);

            accountRepository.save(acc1);
            accountRepository.save(acc2);
            accountRepository.save(acc3);
            accountRepository.save(acc4);

            // Credit Cards
            creditCardRepository.save(new CreditCard(null, acc1.getId(), "4111111111111111", "John Doe", "12/26", 100000, 80000, acc1.getCustomerId(),"123"));
            creditCardRepository.save(new CreditCard(null, acc1.getId(), "4111111111112222", "John Doe", "12/27", 90000, 85000, acc1.getCustomerId(),"456"));

            creditCardRepository.save(new CreditCard(null, acc2.getId(), "4222222222222222", "Jane Smith", "11/25", 120000, 110000, acc2.getCustomerId(),"789"));

            creditCardRepository.save(new CreditCard(null, acc3.getId(), "4333333333333333", "Alice Walker", "10/27", 90000, 85000, acc3.getCustomerId(),"001"));
            creditCardRepository.save(new CreditCard(null, acc3.getId(), "4333333333334444", "Alice Walker", "09/26", 95000, 87000, acc3.getCustomerId(),"987"));

            
            // Debit Cards
            debitCardRepository.save(new DebitCard(null, acc1.getId(), "5111111111111111", "John Doe", "12/26", 50000,123));
            debitCardRepository.save(new DebitCard(null, acc2.getId(), "5222222222222222", "Jane Smith", "11/25", 60000,789));
            debitCardRepository.save(new DebitCard(null, acc3.getId(), "5333333333333333", "Alice Walker", "10/27", 70000,980));

            // Credit Card Transactions
         // Corrected Credit Card Transactions
            creditCardTransactionRepository.save(new CreditCardTransaction(acc1.getId(), "4111111111111111", 2500.50, "Online Shopping", "Amazon",LocalDate.parse("2025-07-10")));
            creditCardTransactionRepository.save(new CreditCardTransaction(acc2.getId(), "4222222222222222", 1800.00, "Flight Booking","Book my Show", LocalDate.parse("2025-07-10")));
            creditCardTransactionRepository.save(new CreditCardTransaction(acc3.getId(), "4333333333333333", 3200.00, "Furniture Purchase","Flipkart", LocalDate.parse("2025-07-10")));
            creditCardTransactionRepository.save(new CreditCardTransaction(acc1.getId(), "4111111111111111", 500.00, "Movie Tickets","Flipkart", LocalDate.parse("2025-07-10")));

            // Credit Card Payments
         // Credit Card Payments
            creditCardPaymentRepository.save(new CreditCardPayment(acc1.getId(), "4111111111111111", 5000.00, LocalDate.parse("2025-07-10"), "Monthly Bill","Gpay"));
            creditCardPaymentRepository.save(new CreditCardPayment(acc2.getId(), "4222222222222222", 4500.00, LocalDate.parse("2025-07-11"), "Online EMI","Online"));
            creditCardPaymentRepository.save(new CreditCardPayment(acc3.getId(), "4333333333333333", 3000.00, LocalDate.parse("2025-07-15"), "Loan Repayment","Online"));

            // Debit Card Transactions
            debitCardTransactionRepository.save(new DebitCardTransaction(acc1.getId(), "5111111111111111", 1200.00, "Grocery Store","Amazon", LocalDate.parse("2025-07-10")));
            debitCardTransactionRepository.save(new DebitCardTransaction(acc2.getId(), "5222222222222222", 900.00, "Petrol Pump","Amazon", LocalDate.parse("2025-07-10")));
            debitCardTransactionRepository.save(new DebitCardTransaction(acc3.getId(), "5333333333333333", 2500.00, "Electronics","Amazon", LocalDate.parse("2025-07-10")));
            debitCardTransactionRepository.save(new DebitCardTransaction(acc1.getId(), "5111111111111111", 700.00, "Pharmacy","Amazon", LocalDate.parse("2025-07-10")));

            // Loans
            loanRepository.save(new Loan(acc1.getId(), acc1.getId(), "Home Loan", 500000.0, 7, 10.0, LocalDate.parse("2026-01-01"), LocalDate.parse("2026-01-01")));
            loanRepository.save(new Loan(acc2.getId(), acc2.getId(), "Car Loan", 300000.0, 9, 5, LocalDate.parse("2026-01-01"), LocalDate.parse("2026-01-01")));
            loanRepository.save(new Loan(acc3.getId(), acc3.getId(), "Education Loan", 200000.0, 8, 4, LocalDate.parse("2026-01-01"), LocalDate.parse("2026-01-01")));

            // Deposits
            depositRepository.save(new Deposit(acc1.getId(), "DEP001", 200000, 3, "Fixed", LocalDate.parse("2026-01-01"),10));
            depositRepository.save(new Deposit(acc2.getId(), "DEP002", 100000, 1, "Recurring", LocalDate.parse("2026-01-01"),10));
            depositRepository.save(new Deposit(acc3.getId(), "DEP003", 150000, 2, "Fixed", LocalDate.parse("2026-01-01"),10));
            depositRepository.save(new Deposit(acc1.getId(), "DEP004", 250000, 4, "Recurring", LocalDate.parse("2026-01-01"),10));
            depositRepository.save(new Deposit(acc2.getId(), "DEP005", 180000, 3, "Fixed", LocalDate.parse("2026-01-01"),10));
            depositRepository.save(new Deposit(acc3.getId(), "DEP006", 220000, 2, "Recurring", LocalDate.parse("2026-01-01"),10));

           // Insurance seed data
            insuranceRepository.save(new Insurance(null, acc1.getId(), "Health", 500000, LocalDate.parse("2026-01-01"), LocalDate.parse("2026-01-01"),"10000","HDFC Health"));
            insuranceRepository.save(new Insurance(null, acc2.getId(), "Life", 1000000, LocalDate.parse("2026-06-01"), LocalDate.parse("2026-01-01"),"10000","HDFC Health"));
            insuranceRepository.save(new Insurance(null, acc3.getId(), "Car", 300000, LocalDate.parse("2026-09-01"), LocalDate.parse("2026-01-01"),"10000","HDFC Health"));


            // Transfers
            transferRepository.save(new Transfer(null, acc1.getId(), acc2.getId(), 15000, LocalDate.parse("2025-07-17"),"Amazon"));
            transferRepository.save(new Transfer(null, acc2.getId(), acc1.getId(), 10000, LocalDate.parse("2025-07-18"),"Grocery purchase"));
            transferRepository.save(new Transfer(null, acc3.getId(), acc1.getId(), 5000, LocalDate.parse("2025-07-19"),"Home Loan"));

        };
    }
}
