package com.day17.springCore;


import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("com/day17/springCore/application-context.xml");
		
	 Programm01 bean1 =	context.getBean("program", Programm01.class);
	 
 	 Programm01 bean2 = context.getBean("program",Programm01.class);
 	 
 	 
 	 System.out.println("Is the hashcode is same ? ");
 	 
 	 System.out.println("Ans :" +(bean1.hashCode()==bean2.hashCode()));
 	 
 	 System.out.println(bean1.hashCode());
 	 System.out.println(bean2.hashCode());
 	}

}
