package com.day19.springCore;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
@interface Student {
	public String name();
	
	public int id();
	
}

@Student(name = "vaibhav", id=101)
class University{
	
}

@Student(name = "Mohan" ,id = 102)
class BTechStudent{
	
		
}

public class Program01 {
	
	public static void main(String[] args) {
		University u1 = new University();
		BTechStudent b1 = new BTechStudent();
		
		System.out.println(u1);
		
		System.out.println(b1);
		
		System.out.println("*******For 1st class**********");
		
		
		// 1.How to get the information About the  sublclasses go to the class 
		  Class<University>  myclass1 =  University.class;
		  
		  //2.Get the Annotatios 
		 Student annotation =  myclass1.getAnnotation(Student.class);
		 
		 
		 //3.get information about class1
		 System.out.println("Name :"+annotation.name());
		 
		 System.out.println("Id :"+annotation.id());
		 /*4.Without used reflection API it take NullPointerException and  go the auther above and call retention
		 to make compile time to runtime and @Retention(RetentionPolicy.RUNTIME) FROM MAKE CT TO RT */

		 
		 System.out.println("********For 2nd class*********");
		 //1. get the class 
		 Class<BTechStudent> myclass2 = BTechStudent.class; //<BTechStudent> or <?> both same work
		 
		 //2.get the annotation of class
		 
		 Student annotation2 = myclass2.getAnnotation(Student.class);
		 
		 //3.get the information about class2
		 
		 System.out.println("Name :"+annotation2.name());
		 System.out.println("Id :"+annotation2.id());
		 
		 /*4.Without used reflection API it take NullPointerException and  go the auther above and call retention
		 to make compile time to runtime and @Retention(RetentionPolicy.RUNTIME) FROM MAKE CT TO RT */


		 
		  
	}
 

}
