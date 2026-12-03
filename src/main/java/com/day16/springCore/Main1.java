package com.day16.springCore;


//solution for this main class to with anonymous class


interface I2 {
	public int m1();
}
public class Main1 {
	public static void main(String[] args) {
		
		/*Solution 1 : Anonymous class Example (Multiple Object)
		 I1 ref = new I1() {
			
			@Override
			public int m1() {
				return 100;
			}
		};
		
		I1 ref2 = new I1() {
			
			@Override
			public int m1() {
				// TODO Auto-generated method stub
				return 200;
			}
		};
		
		System.out.println(ref.m1());
		System.out.println(ref2.m1());*/
		
		//Solution 2 : Lambada Expression  with return type
		I1 ref = ()->{
			return 100;
		};
		
		I1 ref2 = ()->{
			return 200;
		};
		System.out.println(ref2.m1());
		System.out.println(ref.m1());
		
		
	}
}
