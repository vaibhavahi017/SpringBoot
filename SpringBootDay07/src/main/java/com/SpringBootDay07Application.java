package com;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.component.Student;

@SpringBootApplication
public class SpringBootDay07Application {

	public static void main(String[] args) {
		ApplicationContext context=
		SpringApplication.run(SpringBootDay07Application.class, args);
		
	Student	bean=context.getBean("student",Student.class);
	System.out.println(bean);
	System.out.println("Grade as :"+bean.getAverage());
	}

}
