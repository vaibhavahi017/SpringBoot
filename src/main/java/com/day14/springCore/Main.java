package com.day14.springCore;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
	
	public static void main(String[] args) {
		ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("com/day14/springCore/application-context.xml");
		
	Student01 bean = context.getBean("student01" ,Student01.class);
	System.out.println(bean);
//	bean.init();
//	bean.destroy();
	context.close();
	
	}

}
