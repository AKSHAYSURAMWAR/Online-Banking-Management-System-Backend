package com.bank.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.bank.entity.Account;
import com.bank.service.AccountService;
import com.bank.service.CustomerService;

@RestController
@CrossOrigin("*")
public class AdminController {

	@Autowired
	private CustomerService customerService;
	
	@Autowired
	private AccountService accountService;
	
	@GetMapping("/getTotalCustomer")
	public Long getTotalCustomer() {
		
		return customerService.getTotalCustomer();
		
	}
	
	@GetMapping("/getTotalAccount")
	public Long getTotalAccount() {
		
		return accountService.getTotalAccount();
	}
	
	@GetMapping("/searchCustomer/{searchValue}")
	public Account getDataBysearch(@PathVariable("searchValue") Long searchValue ) {
		
		return accountService.getAccountDetailsByAccountNumber(searchValue);
	}
}
