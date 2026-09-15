package com.day16.springCore;


//why was the class level reduce
interface I1 {
	public int m1();
}

class programm implements I1{
	@Override
	public int m1() {
		// TODO Auto-generated method stub
		return 100;
	}
}

class programm02 implements I1{
	@Override
	public int m1() {
		// TODO Auto-generated method stub
		return 200;
	}
}

public class Main {
	
	public static void main(String[] args) {
		programm p1  = new programm();
		System.out.println(p1.m1());
		
		programm02 p2 = new programm02();
		System.out.println(p2.m1());
	}

}
