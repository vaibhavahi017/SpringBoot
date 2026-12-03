package com;




import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.core.env.Environment;

import com.controller.Chip;
import com.controller.Robot;

@SpringBootApplication
public class Application {

	@Autowired
	private Environment environment;
	@Bean
	public Chip chip() {
		Chip chip=new Chip();
		chip.setChipCompany(environment.getProperty("chipCompany"));
		chip.setTypeOfchip(environment.getProperty("typeOfchip"));
		chip.setManufactureDate(environment.getProperty("manufatureDate"));
		
		
		
		return chip;
	}
	
	
	
	public static void main(String[] args) {
		ApplicationContext context =
		SpringApplication.run(Application.class, args);
		 
             Chip bean	=context.getBean("chip",Chip.class);
             System.out.println(bean);
             
             Robot bean2 = context.getBean("Chitti-Robo",Robot.class);
             bean2.makeRobotActivated();   
	}

}
