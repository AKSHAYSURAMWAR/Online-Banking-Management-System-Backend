package com.bank.service;

import java.util.List;

import com.bank.entity.TransactionHistory;

public interface TransactionService {
	
	public void saveCreditAndDebitAmmountHistory( TransactionHistory transactionHistory);
	
	public List<TransactionHistory> getTransactionHistoryByAccountId(Long accId);

}
