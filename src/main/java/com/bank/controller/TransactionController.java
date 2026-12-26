package com.bank.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bank.entity.Account;
import com.bank.entity.TransactionHistory;
import com.bank.service.AccountService;
import com.bank.service.TransactionService;

@RestController
@CrossOrigin("*")
public class TransactionController {
	
	@Autowired
	private AccountService accountService;

	@Autowired
	private TransactionService transactionService;
	
	@PostMapping("/creditAndDebitAmmount/{accountId}/{transactionType}/{amount}")
	public ResponseEntity<String> creditAndDebitTransactions(@PathVariable("accountId") int id, @PathVariable("transactionType") String transactionType,@PathVariable("amount") Double amount) {

	    try {
	        Account account = accountService.getAccountDetailsById(id);

	        if (amount == null || amount <= 0) {
	            return ResponseEntity
	                    .badRequest()
	                    .body("Amount must be greater than zero");
	        }

	        if (!transactionType.equals("CREDIT") &&!transactionType.equals("DEBIT")) {

	            return ResponseEntity
	                    .badRequest()
	                    .body("Invalid transaction type");
	        }

	        if (transactionType.equals("CREDIT")) {

	            TransactionHistory transactionHistory = new TransactionHistory();

	            transactionHistory.setAccount(account);
	            transactionHistory.setTransactionType(transactionType);
	            transactionHistory.setAmount(amount);
	            transactionHistory.setTransactionDate(LocalDateTime.now().toString());

	            transactionHistory.setBalanceAfter(account.getBalance() + amount);

	            transactionService.saveCreditAndDebitAmmountHistory(transactionHistory);

	            account.setBalance(account.getBalance() + amount);

	            accountService.saveAccountDetails(account);

	        } else {

	            if (account.getBalance() < amount) {

	                return ResponseEntity
	                        .badRequest()
	                        .body("Insufficient Balance");
	            }

	            TransactionHistory transactionHistory = new TransactionHistory();

	            transactionHistory.setAccount(account);
	            transactionHistory.setTransactionType(transactionType);
	            transactionHistory.setAmount(amount);
	            transactionHistory.setTransactionDate( LocalDateTime.now().toString());

	            transactionHistory.setBalanceAfter(account.getBalance() - amount);

	            transactionService.saveCreditAndDebitAmmountHistory( transactionHistory);

	            account.setBalance(account.getBalance() - amount);

	            accountService.saveAccountDetails(account);
	        }

	        return ResponseEntity.ok("Transaction completed successfully");

	    } catch (Exception e) {

	        e.printStackTrace();

	        return ResponseEntity
	                .status(HttpStatus.INTERNAL_SERVER_ERROR)
	                .body("Transaction failed: " + e.getMessage());
	    }
	}
}
