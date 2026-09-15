package com.day15.springCore;

public class TransactionService {
	
	  private BankDatabase bankDatabase;

	    // Setter method
	    // Spring IoC will inject BankDatabase here
	    public void setBankDatabase(BankDatabase bankDatabase) {
	        this.bankDatabase = bankDatabase;
	    }

	    public void transferMoney() {

	        System.out.println("Transaction Service");

	        bankDatabase.connectDatabase();

	        System.out.println("Money transferred successfully");
	    }

}
