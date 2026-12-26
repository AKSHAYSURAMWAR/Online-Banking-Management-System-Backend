package com.bank.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bank.entity.Account;
import java.util.List;


public interface AccountRepository extends JpaRepository<Account, Integer> {

	public Account findByAccountNumber(Long accountNumber);
}
