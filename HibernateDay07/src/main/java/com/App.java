package com;

import java.time.LocalDateTime;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App 
{
    public static void main( String[] args ) 
    {
    	
    	   Configuration configuration = new Configuration();
    	   configuration.configure("com/hibernate-cnf.xml");
    	   
    	   SessionFactory factory  = configuration.buildSessionFactory();
    	   
    	   Address address = new Address();
    	   address.setStreet("Hitech_Thub");
    	   address.setCity("Hyd");
    	   address.setPinCode(12345);
    	     
    	   
    	   Employee employee = new Employee();
    	   employee.setName("Ram");
    	   employee.setCompanyName("TCS");
    	   employee.setContactNumber("1222");
    	   employee.setEmailId("ganesh@gmail.com");
    	   employee.setLoginTime(LocalDateTime.of(2026, 10, 16, 11, 0));
    	   employee.setAddress(address);
    	   
    	   Session session = factory.openSession();
    	   Transaction transaction = session.beginTransaction();
    	   session.persist(employee);
    	   transaction.commit();
    	   session.close();
    }
}
