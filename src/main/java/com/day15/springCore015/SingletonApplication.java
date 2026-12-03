package com.day15.springCore015;

public class SingletonApplication {
	
	
	//rule 1 :private static refference hold the one and only one instance of class
	private static SingletonApplication ref = null;

	
	//rule 2 : private constructor block object creation from outside the classes
	
	private  SingletonApplication() {
		
	}
	
	//rule 3 : public static method controls the object creation and access
	
	public static SingletonApplication getobject() {
		//create the object only if does not already exist
		
		if(ref ==null) {
			ref = new SingletonApplication();
		}
		return ref;
	}
	
	
	

}
