package com.nit;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.junit.Before;
import org.junit.Test;

public class ProductDaoTest {
	
	private Connection connection;
	private int id =101;
	ProductDao dao;
	String driverName;
	String url;
	String username;
	String password;
	
	@Before
	public void setUp() {
		driverName="oracle.jdbc.driver.OracleDriver";
		url ="jdbc:oracle:thin:@localhost:1521:ORCL";
		username="VAIBHAV09";
		password ="VAIBHAV09";
		
		dao = new ProductDao();
		String query = "delete from product001 where id=?";
		
		try {
			Class.forName(driverName);
			connection =DriverManager.getConnection(url,username,password);
			PreparedStatement pstmt =connection.prepareStatement(query);
			pstmt.setInt(1, id);
			pstmt.executeUpdate();
			
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	@Test
	public void insertTest() {
		int result = dao.insertData(id, "Apple");
		assertEquals(result, 1);
		String query = "select name from product001 where id=?";
		
		try {
			Class.forName(driverName);
			connection =DriverManager.getConnection(url,username,password);
			PreparedStatement pstmt = connection.prepareStatement(query);
			pstmt.setInt(1, id);
			  ResultSet executeQuery =  pstmt.executeQuery();
			  assertTrue(executeQuery.next());
			  
			  assertEquals(executeQuery.getString(1), "Apple");
			  
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	

}
