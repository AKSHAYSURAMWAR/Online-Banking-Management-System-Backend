package com.bank.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class TransactionHistory {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	 private Long id;
	 
	 private String  transactionType;   //Deposity or Withdraw 
	 
	 private double amount; 
		 
	 private double balanceAfter; 
		 
	 private String transactionDate;
	 
	 @ManyToOne(cascade = CascadeType.ALL)
	 @JoinColumn(name="account_id" , nullable=false)
	 @JsonBackReference
	 private Account account;

	 public TransactionHistory() {
		super();
		// TODO Auto-generated constructor stub
	 }

	 public TransactionHistory(Long id, String transactionType, double amount, double balanceAfter,
			String transactionDate, Account account) {
		super();
		this.id = id;
		this.transactionType = transactionType;
		this.amount = amount;
		this.balanceAfter = balanceAfter;
		this.transactionDate = transactionDate;
		this.account = account;
	 }

	 public Long getId() {
		 return id;
	 }

	 public void setId(Long id) {
		 this.id = id;
	 }

	 public String getTransactionType() {
		 return transactionType;
	 }

	 public void setTransactionType(String transactionType) {
		 this.transactionType = transactionType;
	 }

	 public double getAmount() {
		 return amount;
	 }

	 public void setAmount(double amount) {
		 this.amount = amount;
	 }

	 public double getBalanceAfter() {
		 return balanceAfter;
	 }

	 public void setBalanceAfter(double balanceAfter) {
		 this.balanceAfter = balanceAfter;
	 }

	 public String getTransactionDate() {
		 return transactionDate;
	 }

	 public void setTransactionDate(String transactionDate) {
		 this.transactionDate = transactionDate;
	 }

	 public Account getAccount() {
		 return account;
	 }

	 public void setAccount(Account account) {
		 this.account = account;
	 }

	 @Override
	 public String toString() {
		return "TransactionHistory [id=" + id + ", transactionType=" + transactionType + ", amount=" + amount
				+ ", balanceAfter=" + balanceAfter + ", transactionDate=" + transactionDate + ", account=" + account
				+ "]";
	 }
	 
	 
}
