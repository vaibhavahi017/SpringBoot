package com.day15.springCore;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
	
	  public static void main(String[] args) {

	        // Create Spring IoC Container
	        ApplicationContext container =
	                new ClassPathXmlApplicationContext(
	                        "com/day15/springCore/applicationContext.xml");

	        // Get AccountService object from Spring
	        AccountService accountService =
	                container.getBean(
	                        "accountService",
	                        AccountService.class);

	        // Get TransactionService object from Spring
	        TransactionService transactionService =
	                container.getBean(
	                        "transactionService",
	                        TransactionService.class);

	        // Call AccountService
	        accountService.createAccount();

	        System.out.println("----------------------");

	        // Call TransactionService
	        transactionService.transferMoney();

	        System.out.println("----------------------");

	        // Get BankDatabase object from Spring
	        BankDatabase db1 =
	                container.getBean(
	                        "bankDatabase",
	                        BankDatabase.class);

	        // Get BankDatabase again
	        BankDatabase db2 =
	                container.getBean(
	                        "bankDatabase",
	                        BankDatabase.class);

	        // Check whether both references point
	        // to the same object
	        System.out.println("db1 == db2 : " + (db1 == db2));
	    }

}
