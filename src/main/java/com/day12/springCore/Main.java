package com.day12.springCore;

import java.awt.RenderingHints.Key;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("com/day12/springCore/application-context.xml");
		
NotificationService 	bean =context.getBean("service",NotificationService.class);
System.out.println(bean);

System.out.println("====================");
System.out.println("Services Are : ");

bean.getNotificationTypeService().stream().forEach(System.out::println);

System.out.println("***************************");

System.out.println("For Regions Are : ");
bean.getServiceRegions().stream().forEach(System.out::println);

System.out.println("###########################");
System.out.println("Service Provider");

bean.getNotificationProvider().forEach((Key,Value)->System.out.println(Key +"--------------"+Value));

System.out.println("------------------------");
System.out.println("Basic Configuration");
bean.getBasicConfProperties().forEach((Key, Value)->System.out.println(Key +"-------------"+Value));



	}

}
