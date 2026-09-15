package com.day20.springCore;

public class C {
//HAS-A RELATION OF A CLASS  
	A a;

	
//	public C() {
//		System.out.println("C class Object");
//	}
//	
//public C(A a) {
//	super();
//	this.a = a;
//}
	
	public void setA(A a) {
		this.a = a;
	}

	@Override
	public String toString() {
		return "C [a=" + a + "]";
	}


 

	
	
}
