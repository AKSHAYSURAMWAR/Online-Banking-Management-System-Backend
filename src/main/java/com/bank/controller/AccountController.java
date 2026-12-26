package com.bank.controller;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.Random;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bank.entity.Account;
import com.bank.entity.Customer;
import com.bank.entity.TransactionHistory;
import com.bank.service.AccountService;
import com.bank.service.CustomerService;
import com.bank.service.EmailHandalingService;

@RestController
@CrossOrigin("*")
public class AccountController {

	@Autowired
	private AccountService accountService;

	@Autowired
	private CustomerService customerService;

	@Autowired
	EmailHandalingService emailHandalingService;

	@PostMapping("/createNewBanKAcc/{accType}/{balance}/{id}")
	public ResponseEntity<String> createNewBanlAcc(@PathVariable("accType") String accountType,
			@PathVariable("balance") double balance, @PathVariable("id") Long id) {

		try {

			Customer customerDetails = customerService.getCustomerDataById(id);

			Random random = new Random();

			Long accNo = 1000000000L + random.nextLong(9000000000L);

			Account accountObj = new Account();

			accountObj.setAccountType(accountType);
			accountObj.setCustomer(customerDetails);
			accountObj.setAccountNumber(accNo);
			accountObj.setBalance(balance);

			Account saveAccountDetails = accountService.saveAccountDetails(accountObj);

			if (saveAccountDetails == null) {
				throw new RuntimeException("Account creation failed");
			}

			String to = saveAccountDetails.getCustomer().getEmail();

			String subject = "CJC Bank - Account Created";

			String body = "Dear " + saveAccountDetails.getCustomer().getFirstName()
					+ ",\n\nYour bank account has been created successfully." + "\nAccount Number: "
					+ saveAccountDetails.getAccountNumber() + "\n\nThank you for choosing CJC Bank.";

			// Send welcome email
			emailHandalingService.welcomeEmailSendService(to, subject, body);

			return ResponseEntity.status(HttpStatus.CREATED).body("Bank account created successfully");

		} catch (Exception e) {

			e.printStackTrace();

			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body("Unable to create bank account: " + e.getMessage());
		}
	}

	@GetMapping("/getTransactionHistory/{accId}")
	public ResponseEntity<?> getTransactionHistoryByAccId(@PathVariable("accId") Integer accId) {

		try {

			Account accountDetailsById = accountService.getAccountDetailsById(accId);

			List<TransactionHistory> transactionHistoryByAccountId = accountDetailsById.getTransactionHistory();

			return ResponseEntity.ok(transactionHistoryByAccountId);

		} catch (Exception e) {

			e.printStackTrace();

			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body("Unable to fetch transaction history: " + e.getMessage());
		}
	}

	@GetMapping("/getAccountDetails/{accountNo}")
	public ResponseEntity<?> getAccountDetails(@PathVariable("accountNo") Long accountNo) {
		try {
			Account accountDetails = accountService.getAccountDetailsByAccountNumber(accountNo);
			if (accountDetails == null) {
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Invalid account number");
			}
			return ResponseEntity.ok(accountDetails);
		} catch (Exception e) {
			e.printStackTrace();
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Unable to fetch account details");
		}
	}

	@GetMapping("/downloadCustomerExcel/{accId}")
	public byte[] downloadCustomerExcel(@PathVariable("accId") Integer accId) throws IOException {

		Account accountDetailsById = accountService.getAccountDetailsById(accId);
		List<TransactionHistory> transactionHistoryByAccountId = accountDetailsById.getTransactionHistory();

		XSSFWorkbook workbook = new XSSFWorkbook();

		XSSFSheet sheet = workbook.createSheet("Customer Transactions");

		Row headerRow = sheet.createRow(0);

		String[] headers = { "ID", "Transaction Type", "Amount", "Balance After", "Transaction Date" };

		// Insert headers
		for (int i = 0; i < headers.length; i++) {
			Cell cell = headerRow.createCell(i);
			cell.setCellValue(headers[i]);
		}

		// Insert customer data
		int rowNum = 1;

		for (TransactionHistory transactions : transactionHistoryByAccountId) {

			Row row = sheet.createRow(rowNum++);

			row.createCell(0).setCellValue(transactions.getId());
			row.createCell(1).setCellValue(transactions.getTransactionType());
			row.createCell(2).setCellValue(transactions.getAmount());
			row.createCell(3).setCellValue(transactions.getBalanceAfter());
			row.createCell(4).setCellValue(transactions.getTransactionDate());

		}

		// Automatically adjust column width
		for (int i = 0; i < headers.length; i++) {
			sheet.autoSizeColumn(i);
		}

		// Convert workbook into byte array
		ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

		workbook.write(outputStream);
		workbook.close();

		return outputStream.toByteArray();

	}

}