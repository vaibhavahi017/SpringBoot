package com.day11.springCore;

public class University {
	
	private String uname;
	private int ucode;
	private String uAddress;
	
	//create a composition to access the Student class property
	
	private Student student;
	
	static {
		System.out.println("University Class Loaded");
	}

	//generate default university Ctor
	public University() {
		System.out.println("University Constructor executed");
	}

	
	//generate university parametrizes Ctor
	public University(String uname, int ucode, String uAddress, Student student) {
		System.out.println("university parameter ctor");
		this.uname = uname;
		this.ucode = ucode;
		this.uAddress = uAddress;
		this.student = student;
	}

	
	//generate getter and setter method

	/*public String getUname() {
		return uname;
	}


	public void setUname(String uname) {
		System.out.println("setter for university name");
		this.uname = uname;
	}


	public int getUcode() {
		return ucode;
	}


	public void setUcode(int ucode) {
		System.out.println("setter for university code");
		this.ucode = ucode;
	}


	public String getuAddress() {
		return uAddress;
	}


	public void setuAddress(String uAddress) {
		System.out.println("setter for university address");
		this.uAddress = uAddress;
	}


	public Student getStudent() {
		return student;
	}


	public void setStudent(Student student) {
		this.student = student;
	}*/


	//generate toString() method
	@Override
	public String toString() {
		return "University [uname=" + uname + ", ucode=" + ucode + ", uAddress=" + uAddress + ", student=" + student
				+ "]";
	}
	
	
	
	
	
	
	

}
