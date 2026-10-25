package com.soft.nit.day01;

class Employee {
	String name;
	double sal;
	
	
	
	public Employee(String name, double sal) {
		super();
		this.name = name;
		this.sal = sal;
	}



	public void display() {
		System.out.println("Name :"+name);
		System.out.println("Salary :"+sal);
	}

}

class Developer extends Employee{
	
	
	public Developer(String name, double sal) {
		super(name, sal);
	}

	public void work() {
		System.out.println("Developer Writess Code");
	}
}

class Manager extends Developer{
	
	
	public Manager(String name, double sal) {
		super(name, sal);
	}

	public void work() {
		System.out.println("manager manage the teaam");
	}
}

class Tester extends Manager{

	public Tester(String name, double sal) {
		super(name, sal);
	}
	
	public void work() {
		System.out.println("Tester test the application");
	}
	
}


public class Project01 {
	public static void main(String[] args) {
		Developer d1  = new Developer("Vaibahv", 47000);
		Manager m1=new Manager("Radha", 70000);
		Tester t1 =new Tester("Nirbhay", 23000);
		
		d1.display();
		d1.work();
		System.out.println();
		m1.display();
		m1.work();
		System.out.println();
		
		t1.display();
		t1.work();
	}

}
