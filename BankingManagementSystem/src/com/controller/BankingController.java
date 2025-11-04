package com.controller;
import java.util.Collection;
import java.util.LinkedHashMap;
import com.model.Account;
import com.model.CurrentAccount;
import com.model.Customer;
import com.model.SavingsAccount;
public class BankingController {
	LinkedHashMap<String, Customer> customers = new LinkedHashMap<String, Customer>();
	LinkedHashMap<String, Account> accounts = new LinkedHashMap<String, Account>();
	public void createCustomer(String id, String name) {
		if(customers.containsKey(id)) {
			System.out.println("Customer ID already exist");
		}
		else {
			Customer customer = new Customer(id, name);
			customers.put(id,  customer);
			System.out.println("Customer created successfully........");
		}
	}
	public void createAccount(String type, String cus_id, String acc_number, double balance) {
		if(customers.containsKey(cus_id)) {
			if(accounts.containsKey(acc_number)) {
				System.out.println("Account already exist");
			} else {
				Customer customer = customers.get(cus_id);
		        if(type.equals("Current")) {
		        	Account account = new CurrentAccount(acc_number, customer, balance);
		        	accounts.put(acc_number,  account);
		        	System.out.println("Current account created successfully");
		        }
		        else if(type.equals("Savings")) {
		        	Account account = new SavingsAccount(acc_number, customer, balance);
		        	accounts.put(acc_number,  account);
		        	System.out.println("Savings account created successfully");
		        }
		        else {
		        	System.out.println("Invalid account type");
		        	
		        }
		        	
		     }
		}
		else 
		{
			System.out.println("Invalid customer ID:");
		}
		
	}
	public void depositAmount(String dep_number, double dep_amount) {
		if(accounts.containsKey(dep_number)) {
			Account account = accounts.get(dep_number);
			account.deposit(dep_amount);
			System.out.println("Amount deposited successfully........");
		}
		else {
			System.out.println("Invalid account number");
		}	
	}
	public void withdrawAmount(String with_number, double with_amount) {
		if(accounts.containsKey(with_number)) {
			Account account = accounts.get(with_number);
			account.withdraw(with_amount);
		}
		else {
			System.out.println("Invalid account number");
		}
	}
	public void checkBalance(String check_number) {
		if(accounts.containsKey(check_number)) {
			Account account = accounts.get(check_number);
			System.out.println(account.getBalance());
		}
		else {
			System.out.println("Invalid account number");
		}	
	}
	public void getAllAccounts() {
		Collection<Account> obj = accounts.values();
		for(Account acc : obj) {
			System.out.println(acc);
				
		}
	}
	
}
