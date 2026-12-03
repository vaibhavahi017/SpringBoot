package com.day18.springCore;

public class Program02 {
	
	public static void getLogic (int a) {
		
		System.out.println("Method Started");
		
		if(a==20) {
			System.out.println("Logic Match");
		}
		System.out.println("Logic End");
		System.out.println("Method End");
	}
	
	public static void main(String[] args) {
		System.out.println("Main Started");
		
		Program02.getLogic(10);
		System.out.println("Main End");
	}
	

}
