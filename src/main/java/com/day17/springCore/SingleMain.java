package com.day17.springCore;

public class SingleMain {
	public static void main(String[] args) {
		Runnable r1 =()->{
			SingleTonProgram ref = SingleTonProgram.getObject();
			System.out.println(Thread.currentThread().getName());
			System.out.println(ref.hashCode());
		};
		
		Thread t1 = new Thread(r1);
		Thread t2 = new Thread(r1);
		
		t1.start();
		t2.start();
	}

}
