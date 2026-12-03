package com.day17.springCore;

public class SingleTonProgram {
	
	private static SingleTonProgram ref = null;

	private  SingleTonProgram() {
		
	}
	
	public static SingleTonProgram getObject() {
		
		if (ref == null) {
			System.out.println("Wait , i will create the object...");
			
			try {
				Thread.sleep(5000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			ref = new SingleTonProgram();
		}
		return ref;
	}
	
		

}
