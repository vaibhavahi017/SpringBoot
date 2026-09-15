package com.day15.springCore015;

class Application1 {
	public void fetchObject() {
		SingletonApplication ref1 = SingletonApplication.getobject();
		System.out.println(ref1.hashCode());
	}

}

class  Application2 {
	public void fetchObject() {
		SingletonApplication ref1 = SingletonApplication.getobject();
		System.out.println(ref1.hashCode());
	}
}

public class Main {
	public static void main(String[] args) {
//		Application1 a1 = new Application1();
//		Application2 a2 = new Application2();
		
		
	}

}
