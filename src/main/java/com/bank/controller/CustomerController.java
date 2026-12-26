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
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.bank.entity.Customer;
import com.bank.service.CustomerService;

@RestController
@CrossOrigin("*")
public class CustomerController {
	
	@Autowired
	private CustomerService customerService;

	@PostMapping("/saveCustomerDetails")
	public ResponseEntity<String> saveCustomerDetails(@RequestBody Customer customer) {
		
		try {
			
			customer.setSignUpDate(LocalDateTime.now());
			customerService.saveCustomerDetails(customer);
			return ResponseEntity.ok("Customer saved successfully");
		} catch (Exception e) {
			return ResponseEntity
	                .status(HttpStatus.INTERNAL_SERVER_ERROR)
	                .body("Error while saving customer: " + e.getMessage());
		}
		
		
	}
	
	@PutMapping("/updateCustomerDetails")
	public ResponseEntity<?> updateCustomerDetails(
	        @RequestBody Customer customer) {

	    try {

	        Customer updatedCustomer = customerService.updateCustomerDetails(customer);
	        return ResponseEntity.ok(updatedCustomer);

	    } catch (Exception e) {

	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
	    }
	}
	
	@GetMapping("/loginIntoBankApp/{email}/{password}")
	public ResponseEntity<?> loginIntoBankApp(@PathVariable("email") String userName, @PathVariable("password") String password) {

	    try {
	    	System.out.println("userName "+userName);
	    	System.out.println("password "+password);
	        Customer customer = customerService.getCustomerByEmailAndPasseord(userName.trim(), password.trim());
	        System.out.println("loginIntoBankApp : "+ customer);
	        return ResponseEntity.ok(customer);

	    } catch (Exception e) {

	        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(e.getMessage());
	    }
	}
	
	@GetMapping("/getAllCustomers")
	public ResponseEntity<?> getAllCustomersData() {

	    try {

	        List<Customer> customerList =
	                customerService.getAllCustomersData();

	        return ResponseEntity.ok(customerList);

	    } catch (Exception e) {

	        return ResponseEntity
	                .status(HttpStatus.INTERNAL_SERVER_ERROR)
	                .body("Error while fetching customers: " + e.getMessage());
	    }
	}
}
