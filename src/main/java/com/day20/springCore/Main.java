package com.day20.springCore;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
	public static void main(String[] args) {
		
	//create IOC container	
	System.out.println("Main");	
	ApplicationContext context = new ClassPathXmlApplicationContext("com/day20/springCore/application-context.xml");
	 // the IOC containwer cretaed the object 	
	
	
  /*	A bean1 = context.getBean("a" ,A.class);
	B bean2 = context.getBean("b" ,B.class);
	C bean3 = context.getBean("c" ,C.class);
	
	System.out.println(bean1.hashCode()==bean2.hashCode());
	System.out.println(bean2.hashCode()==bean3.hashCode());
	System.out.println(bean3.hashCode()==bean1.hashCode()); */
	
//	System.out.println(bean1);
//	System.out.println(bean2);
//	System.out.println(bean3);
	}

} 
