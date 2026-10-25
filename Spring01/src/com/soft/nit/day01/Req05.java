package com.soft.nit.day01;

class Pro03{
	public float m1() {
		//public int m1() change keli float madhi
		return 10.5f; //error found in child class ,method levl and field level 
		//to solve this errror used type casting
	}
}

class Pro04 {
	Pro03 p3; //composition that HAS a relation
	public int myMethod() { //create my own method
		p3=new Pro03();
		int data =(int) p3.m1();
		return data*data;
		
	}
}
//by using compositon classes will be less frazile 

class User01{
	Pro04 p4;
	public int result() {
		p4=new Pro04();
		int value = p4.myMethod();
		return value;
	}
}
public class Req05 {
	public static void main(String[] args) {
		User01 u1= new User01();
		int result =u1.result();
		System.out.println(result);
	}

}
