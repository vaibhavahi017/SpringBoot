package com.day10.springCore;

public class Student {
	private String name;//vaibhav
	private int id;//101
	
	static {
		System.out.println("Classs Loaded...");
	}
	
	public Student() {
		System.out.println("Object Created..");
	}
	
	// i want to store value using Contrctor
	
	
public Student(String name, int id) {
	super();
	System.out.println("through constructor injection");
	this.name = name;
		this.id = id;
}
	
	
	
	public String getName() {
		return name;
	}
	

	public void setName(String name) {
		System.out.println("through setter injection for name");
		this.name = name;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		System.out.println("through setter injection for id");
		this.id = id;
	}
	 
	@Override
	public String toString() {
		return "Student [name=" + name + ", id=" + id + "]";
	}
	
	

}
