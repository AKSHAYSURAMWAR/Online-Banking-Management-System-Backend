package com.bank.serviceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bank.entity.Customer;
import com.bank.repository.CustomerRepository;
import com.bank.service.CustomerService;

@Service
public class CustomerServiceImpl implements CustomerService {

	@Autowired
	private CustomerRepository customerRepository;
	
	@Override
	public void saveCustomerDetails(Customer customer) {
		customerRepository.save(customer);
	}

	@Override
	public Customer getCustomerByEmailAndPasseord(String userName, String password) {
		// TODO Auto-generated method stub
		
		return customerRepository.findByEmailAndPassword(userName, password);
		
	}

	@Override
	public Customer getCustomerDataById(Long id) {
		
		return customerRepository.findById(id).get();
	}

	@Override
	public Long getTotalCustomer() {
		
		return customerRepository.count();
	}

	@Override
	public List<Customer> getAllCustomersData() {
		// TODO Auto-generated method stub
		return customerRepository.findAll();
	}

	@Override
	public Customer  updateCustomerDetails(Customer customer) {
		
		try {

	        Customer existingCustomer = customerRepository
	                .findById(customer.getId())
	                .orElseThrow(() -> new Exception(
	                        "Customer not found with ID: " + customer.getId()
	                ));

	        existingCustomer.setFirstName(customer.getFirstName());
	        existingCustomer.setMiddleName(customer.getMiddleName());
	        existingCustomer.setLastName(customer.getLastName());
	        existingCustomer.setEmail(customer.getEmail());
	        existingCustomer.setMobileNo(customer.getMobileNo());
	        existingCustomer.setAge(customer.getAge());
	        existingCustomer.setDob(customer.getDob());
	        existingCustomer.setGender(customer.getGender());
	        existingCustomer.setUsername(customer.getUsername());

	        return customerRepository.save(existingCustomer);

	    } catch (Exception e) {

	         e.printStackTrace();
	         return null;
	    }
		
	}
	
	

	
}
