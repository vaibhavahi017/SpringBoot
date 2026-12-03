package com.nit;


class A{
	int a ;
	int b;
	public A() {
		super();
	}
	public int getA() {
		return a;
	}
	public A setA(int a) {//suppose you add 1000x this return 1000x	
		this.a = a;
		return this; // this is the currentt Object 
	}
	public int getB() {
		return b;
	}
	public A setB(int b) {
		this.b = b;
		return this;
	}
	@Override
	public String toString() {
		return "A [a=" + a + ", b=" + b + "]";
	}
	
	
}
public class Programme01 {
	public static void main(String[] args) {
		//A a = new A();
		//a.setA(200);//this method need the object
		//a.setB(200);//this method also
		
		//instaed of writing above this write 
		A a =new A().setA(100).setB(2000);//this is method chaning but this is drawback its modify the original class
		System.out.println(a);
	}

}
