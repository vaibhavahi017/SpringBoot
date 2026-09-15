package com.day20.springCore;

public class A {
	//HAS-A relation of Bclass
	B b;

	//1.used for checking Object
/*	public A() {
		System.out.println("A class Object");
	}*/
	
	
	// 2. contructor throw the exception next go with setter
	/*public A(B b) {
		super();
		this.b = b;
	}*/


//3 setter Injection
	public void setB(B b) {
		this.b = b;
	}
	
	@Override
	public String toString() {
		return "A [b=" + b + "]";
	}

	
	
	

}
