package com.example.banking.repository;

import com.example.banking.entity.Account;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface AccountRepository extends JpaRepository<Account, Long> {
	
	//Optional<Account> findByEmail(String email);
	@Query(value="select balance from ACCOUNTS where id=?1",nativeQuery= true)
	String getBalance(String accountNumber);
}
