package com.soft.nit.day01;

import java.util.Scanner;

interface Employee01{
	 public void display();
	 
	 public void work();
	
}

class Developer01 implements Employee01{
	String name;
	double sal;
	public Developer01(String name, double sal) {
		super();
		this.name = name;
		this.sal = sal;
	}
	
	@Override
	public void display() {
		System.out.println("Name :"+name);
		System.out.println("Salary :"+sal);
	}
	@Override
	public void work() {
		System.out.println("Developer Write Codes");
	}
}

class Manager01 implements Employee01{
	String name;
	double sal;
	
	
	
	public Manager01(String name, double sal) {
		super();
		this.name = name;
		this.sal = sal;
	}
	@Override
	public void display() {
		System.out.println("Name:"+name);
		System.out.println("Salary :"+sal);
	}
	@Override
	public void work() {
		System.out.println("Manager manage the team");
	}
}

class Tester01 implements Employee01{
	String name;
	double sal;
	
	
	
	public Tester01(String name, double sal) {
		super();
		this.name = name;
		this.sal = sal;
	}
	@Override
	public void display() {
		System.out.println("Name :"+name);
		System.out.println("Salary :"+sal);
	}
	@Override
	public void work() {
		System.out.println("Tester test the application");
	}
}

class EmployeeFactory{// this is create normal java class name EmployeeFactory :it create the correct Employee object based on the user choice
	public static Employee01 createEmployee(int choice , String name, double sal)
/*
* public
  ↓
access modifier

static
  ↓
can be called using class name

Employee
  ↓
return type

createEmployee()
  ↓
method name

int choice
String name
double sal
  ↓
parameters

it mean: Create an employee based on the given choice, name, and salary, and return that employee object.
	 * */
	
	{
		
		if (choice==1) {
			return new Developer01(name, sal);
		}
		else if (choice==2) {
			return new Manager01(name, sal);
		}
		else if (choice ==3) {
			return new Tester01(name, sal);
		}else {
			return null; //why return null Suppose the user enters:5 , there is no employee type 5 therefor the factory cannot create an object
		}
	}
}
public class Project02 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in); //scanner class is to take the input from keyboard
		System.out.println("==============Employee Management System============");
		System.out.println("1.Developer");
		System.out.println("2.Manager");
		System.out.println("3.Tester");
		
		System.out.println("Enter Empoyee Choice:");
		int choice = sc.nextInt();
		sc.nextLine(); // whay used this here :Because nextInt() reads the number but leaves the Enter/newline character in the input buffer.
		
		System.out.println("Enter Employee Name:");
		String name = sc.nextLine();
		
		System.out.println("Enter Employee Salary :");
		double sal = sc.nextDouble();
		
		//Factory Method  : This is main class Communicate wih factory class
		Employee01 emp = EmployeeFactory.createEmployee(choice, name, sal);
		
		if(emp!=null) {
			System.out.println();
			System.out.println("=========Employee Details");
			emp.display();
			System.out.println();
			
			emp.work();
		}else {
			System.out.println("Invalid Employee Type");
		}
		sc.close();
	}

}
