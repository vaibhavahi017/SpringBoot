package com.day20.springCore;

public class B {
	//HAS-A relation of c Class
	C c;

//	  public B() {
//		  System.out.println("B class object");
//	  }
	
	

/*	public B(C c) {
		super();
		this.c = c;
	}*/
	
	
	public void setC(C c) {
		this.c = c;
	}


	@Override
	public String toString() {
		return "B [c=" + c + "]";
	}

	

	

	
	
	
	

}
