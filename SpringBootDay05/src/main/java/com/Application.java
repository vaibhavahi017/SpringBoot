package com;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.core.env.Environment;

import com.component.IPLTeam;
import com.component.Student;

@SpringBootApplication
public class Application {
	@Autowired
	Environment environment;
	
	@Bean
	public IPLTeam iplTeam() {
		IPLTeam team = new IPLTeam();
		team.setTeam(environment.getProperty("team"));
		team.setPlace(environment.getProperty("place"));
		team.setTrophies(Integer.parseInt(environment.getProperty("trophies")));
		
		
		
		return team;
	}
	

	public static void main(String[] args) {
		
		ApplicationContext context=
		SpringApplication.run(Application.class, args);
		Student bean=context.getBean("student",Student.class);
		System.out.println(bean);
		
		IPLTeam bean2 =context.getBean("iplTeam",IPLTeam.class);
		System.out.println(bean2);
		
	}

}
