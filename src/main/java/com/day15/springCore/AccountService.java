package com.day15.springCore;

public class AccountService {
	
	 private BankDatabase bankDatabase;

	    // Setter method
	    // Spring IoC will use this method to inject BankDatabase
	    public void setBankDatabase(BankDatabase bankDatabase) {
	        this.bankDatabase = bankDatabase;
	    }

	    public void createAccount() {

	        System.out.println("Account Service");

	        bankDatabase.connectDatabase();

	        bankDatabase.saveAccount();
	    }
	
	
	
	
}


