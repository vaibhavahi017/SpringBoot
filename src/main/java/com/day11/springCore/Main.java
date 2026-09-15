package com.day11.springCore;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

	public static void main(String[] args) {
		
		/*by using setter injection core java concept through
		//its Traditional way (setter injection)
		Student s1 = new Student();
		s1.setName("vaibhav");
		s1.setId(101);
		s1.setAddress("Parambi");
		
		System.out.println("Student Infornamation :"+s1);
		
		University u1 = new University();
		u1.setUname("DBATU");
		u1.setUcode(123);
		u1.setuAddress("Raigad");
		u1.setStudent(s1);
		
		System.out.println(u1);
		*/
		
		ApplicationContext context = new ClassPathXmlApplicationContext("com/day11/springCore/application-context.xml");
		
		University bean= context.getBean("university" ,University.class);
		
		System.out.println(bean);
		
		/*Student s1 = new Student("def",101,"Parambi");
		
		
		University u1 = new University("nit",123,"nanded",s1);
		System.out.println(u1);*/
		
	}

}
