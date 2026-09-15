package com.day16.springCore;

@FunctionalInterface
interface RBI{
	public void m1();
	
	public default void  loan() {
		System.out.println("Loan Logic From RBI");
	}
	
	public default void deposite() {
		System.out.println("Deposote Logic From RBI");
	}
	
}

class SBI implements RBI{
	
	@Override
	public void m1() {
		// TODO Auto-generated method stub
		
	}
	@Override
	public void loan() {
		System.out.println("Loan Verifies From SBI");
		
	}
}

class ICICI implements RBI{
	
	@Override
	public void deposite() {
		System.out.println("Deposite Verifieed from ICICI");
	}
	
	@Override
	public void m1() {
		// TODO Auto-generated method stub
		
	}
}

public class Program01 {
	public static void main(String[] args) {
		SBI i1 = new SBI();
		i1.deposite();
		i1.loan();
	}

}
