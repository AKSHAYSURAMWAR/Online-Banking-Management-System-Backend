package com.bank.service;

import com.bank.entity.Account;

public interface AccountService {
	
	public Account saveAccountDetails(Account account);
	
	public Account getAccountDetailsById(Integer id);
	
	public Account getAccountDetailsByAccountNumber(Long accountNumber);
	
	public Long getTotalAccount();

}
