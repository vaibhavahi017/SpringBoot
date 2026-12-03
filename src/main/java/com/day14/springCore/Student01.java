package com.day14.springCore;

public class Student01 {
	
	private String name;

	public Student01() {
		System.out.println("1.Constructor Called");
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	
	public void m1() {
		System.out.println("3.Initialized init () Method Called");
		System.out.println("Student Name :"+name);
	}
	
	public void m2() {
		System.out.println("4. For Initiallized Destriy() method Called");
		
	}

	@Override
	public String toString() {
		return "Student01 [name=" + name + "]";
	}
	
	

}
