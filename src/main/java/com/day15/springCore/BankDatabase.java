package com.day15.springCore;

public class BankDatabase {
	
	 private static BankDatabase instance;

	    // Private constructor
	    // Nobody can create object using new outside this class
	    private BankDatabase() {
	        System.out.println("BankDatabase Object Created");
	    }

	    // Method to get the single object
	    public static BankDatabase getInstance() {

	        // Create object only if it does not exist
	        if (instance == null) {
	            instance = new BankDatabase();
	        }

	        // Return the same object
	        return instance;
	    }

	    public void connectDatabase() {
	        System.out.println("Connected to Bank Database");
	    }

	    public void saveAccount() {
	        System.out.println("Account saved successfully");
	    }
}
