package com.bank.service;


import java.util.List;

import com.bank.entity.Customer;

public interface CustomerService {
	
	public void saveCustomerDetails(Customer customer);
	
	public Customer  updateCustomerDetails(Customer customer);
	
	public Customer getCustomerByEmailAndPasseord(String userName, String password);
	
	public Customer getCustomerDataById(Long id);
	
	public Long getTotalCustomer();
	
	public List<Customer> getAllCustomersData();

}
