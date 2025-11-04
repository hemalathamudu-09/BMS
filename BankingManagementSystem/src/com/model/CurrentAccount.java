package com.model;
public class CurrentAccount extends Account {
	private static final double OVER_DRAFT_LIMIT = -10000.00;
	public CurrentAccount(String account_number, Customer customer, double balance) {
		super(account_number, customer, balance);
		
	}
    @Override
	public void withdraw(double amount) {
		if(getBalance() - amount >= OVER_DRAFT_LIMIT) {
			setBalance(getBalance() - amount);
			System.out.println("Amount withdraw successfully......");
		}
		else {
			System.out.println("Over draft limit excedded..........");
		}
	}
}
