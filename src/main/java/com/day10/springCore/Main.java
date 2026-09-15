package com.day10.springCore;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
	public static void main(String[] args) {
		
		/*Is there any issue with this Structure
		Student s1 = new Student("vaibhav",101); by using constuctor
		//s1.setName("vaibhav");
		//s1.setId(101);
		System.out.println(s1);*/
		
		//by using IOC container
		
		ApplicationContext context = new ClassPathXmlApplicationContext("com/day10/springCore/application-context.xml");
		
		//ioc container plz give me the object they give the object because one class has one bean
		Student bean = context.getBean("studentData",Student.class);
		
		System.out.println(bean);//how to add the values go to the aaplication-context and in bean class and provide the in
	}
}
