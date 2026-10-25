package com.soft.nit.day01;

class Program01{
	public void m1() {
		System.out.println("Programme01 m1() method");
		
	}
	public void m2() {
		System.out.println("programme01 m2() method");
	}
}
	class Program02 extends Program01{
		
		@Override
		public void m1() {
			// TODO Auto-generated method stub
			super.m1();
		}
		public void m3() {
			System.out.println("program02 m3()method");
			
		}
		public void m4() {
			System.out.println("program02 m4()method");
		}
	}


public class Req01 {
	public static void main(String[] args) {
//		Program01 p1 = new Program01();
//		p1.m1();
//		p1.m2();
		// parent class functionality are by default present in child class
		Program02 p2 = new Program02();
		p2.m2();
		p2.m3();
		p2.m4();
		p2.m1();
		
		
		
	}

}
