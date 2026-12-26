package com.bank.serviceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bank.entity.Account;
import com.bank.repository.AccountRepository;
import com.bank.service.AccountService;

@Service
public class AccountServiceImpl implements AccountService {
	
	@Autowired
	private AccountRepository accountRepository;

	@Override
	public Account saveAccountDetails(Account account) {
		// TODO Auto-generated method stub
		
		
		 return accountRepository.save(account);
		
	}

	@Override
	public Account getAccountDetailsById(Integer id) {
		
		return accountRepository.findById(id).get();
		
	}

	@Override
	public Account getAccountDetailsByAccountNumber(Long accountNumber) {
		
		return accountRepository.findByAccountNumber(accountNumber);
	}

	@Override
	public Long getTotalAccount() {
		// TODO Auto-generated method stub
		return accountRepository.count();
	}

	

	

}
