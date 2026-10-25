package com.nit;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.connection.ConnectionProvider;
import com.dao.OperationDao;
import com.nit.entity.Student;

public class App 
{
    public static void main( String[] args )
    {
     	Scanner sc = new Scanner(System.in);
     	List<Student> data = new ArrayList<Student>();
     	while(true) {
     		
     	
     	System.out.println("press 1 for insert");
     	System.out.println("press 2 for fetch");
     	System.out.println("press 3 for Exit");
     	System.out.println("press 4 for update");
     	
     	int choice = sc.nextInt();
     	
     	switch (choice) {
		case 1:       
        
        
        
        Student student = null;
        System.out.println("Enter how many student you want to add");
        
        int choice1 = sc.nextInt();
        
        for (int i=1; i<=choice1; i++) {
        	System.out.println("Enter the student name");
        	String name = sc.next();
        	
        	System.out.println("Enter the degree");
        	String degree = sc.next();
        	
        	student = new Student();
        	student.setName(name);
        student.setDegree(degree);
       Boolean b= data.add(student);
        }
        String insertData= OperationDao.insertData(data);
        System.out.println("Status :"+insertData);
     	
		
			
			break;
		case 2 :
			System.out.println(OperationDao.getData(data));
			OperationDao.getData(data).forEach(System.out::println); 
			break;
			
		case 3:
			System.out.println("Thanks for using this app!");
			System.exit(0);
			break;
			
		case 4:
			System.out.println("Enter name for updating the name");
			System.out.println("Enter degree for updating the degree");
			String updateChoice = sc.next();
			
			if(updateChoice.equalsIgnoreCase("name")) {
				System.out.println("Enter the id of update");
				int updateId = sc.nextInt();
				System.out.println("Enter the name of update");
				String updateName = sc.next();
				
				for(Student value : data) {
					if(value.getId()==updateId) {
						
					Student updateData = 	OperationDao.updateData(updateId, updateChoice, updateName);	
						System.out.println("data updated");
						System.out.println(updateData);
					}
					System.out.println("id is not match");
					
			
			}
	}
			else if(updateChoice.equalsIgnoreCase("degree")) {
				System.out.println("Enter the id of update");
				int updateId = sc.nextInt();
				System.out.println("Enter the degree of update");
				String updatedegree = sc.next();
				
				for(Student value : data) {
					if(value.getId()==updateId) {
						
					Student updateData= 	OperationDao.updateData(updateId, updateChoice, updatedegree);
					System.out.println("data updated");
					System.out.println(updateData);
						
					}
					else {
						System.out.println("degree  is not change ");
						
				}
			
			}
	}
						
			break;
			
		default:
			break;
		}
     	
        
        
        
        
     	} 
    }
}
