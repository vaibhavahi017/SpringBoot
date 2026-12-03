package com.day14.springCore;

public class Student {
	
	int s1;

	public Student() {
		System.out.println("Contructor Executed");
	}

	public int getS1() {
		return s1;
	}

	public void setS1(int s1) {
		System.out.println("Setter Method Executed");
		this.s1 = s1;
	}
	
	public void init() {
		System.out.println("One time configuration Done");
		
	}
	
	public void destroy() {
		System.out.println("All Resource Closed");
	}

	@Override
	public String toString() {
		return "Student [s1=" + s1 + "]";
	}
	
	
	
	
	

}
