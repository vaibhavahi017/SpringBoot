package com.dao;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.connection.ConnectionProvider;
import com.nit.entity.Student;

public class OperationDao {
	
	//Dao class which will connect too db and perform the operation
	
	public static String insertData (List<Student> data) {
		Session session = ConnectionProvider.getConnection().openSession();
		Transaction transaction = session.beginTransaction();
		
		for(Student value : data) {
			session.persist(value);
		}
		transaction.commit();
		session.close();
		return "data inserted";
	}
	
	//this method is used for fetch the data to the database
	public static List<Student> getData(List<Student> data){
		Session session = ConnectionProvider.getConnection().openSession();
		Transaction transaction = session.beginTransaction();
		List<Student> result  = new ArrayList<Student>();
		
		for(Student value:data) {
			result.add(session.get(Student.class, value.getId()));
		}
		
		transaction.commit();
		session.close();
		
		return result; 
		
	} 
	
	public static Student updateData(int id,String field,Object ob)
	{
		Session session = ConnectionProvider.getConnection().openSession();
		Transaction transaction = session.beginTransaction();
	 Student student =	session.get(Student.class, id);
	 
	 
	 if(field.equalsIgnoreCase("name")&&ob instanceof String) {
		 String data = (String) ob;
		 student.setName(data);
		 
	 }
	 if(field.equalsIgnoreCase("degree")) {
		 String data = (String) ob;
		 student.setDegree(data);
	 }
	 transaction.commit();
	 session.close();
	 return student;
	}
}
