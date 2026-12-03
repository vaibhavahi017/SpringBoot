package com.day11.springCore;

public class Student {

	private String name;
	private int id;
	private String address;

	static {
		System.out.println("Student class is loaded");
	}
	
	
	//create Student class default Constructor

	public Student() {
	
		System.out.println("Student ctor executed!");
	}

	//creeate Student class parameterised Constructor
	public Student(String name, int id, String address) {
		System.out.println("Student parameterized ctor");
		this.name = name;
		this.id = id;
		this.address = address;
	}
	//create getter and setter method

	/*public String getName() {
		return name;
	}

	public void setName(String name) {
	System.out.println("setter for Student name");
		this.name = name;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
	System.out.println("setter for Student id");
		this.id = id;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
	System.out.println("setter for student address");
		this.address = address;
	}*/

	//toString
	@Override
	public String toString() {
		return "Student [name=" + name + ", id=" + id + ", address=" + address + "]";
	}
	

	

}
