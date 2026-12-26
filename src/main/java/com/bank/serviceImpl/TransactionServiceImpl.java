package com.bank.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bank.entity.TransactionHistory;
import com.bank.repository.TransactionRepository;
import com.bank.service.TransactionService;

@Service
public class TransactionServiceImpl implements TransactionService {
	
	@Autowired
	private TransactionRepository transactionRepository;

	@Override
	public void saveCreditAndDebitAmmountHistory(TransactionHistory transactionHistory) {
		
		transactionRepository.save(transactionHistory);
		
	}

	@Override
	public List<TransactionHistory> getTransactionHistoryByAccountId(Long accId) {
		
		return transactionRepository.findByAccount_id(accId);
	}

}
