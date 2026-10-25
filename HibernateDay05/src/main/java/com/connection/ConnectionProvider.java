package com.connection;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class ConnectionProvider {
	
	private static SessionFactory factory=null;
	
	private ConnectionProvider() {
		
	}
	
	public static SessionFactory getConnection() {
		if(factory==null) {
			Configuration cfg  = new Configuration();
	        cfg.configure("resource/hibernate-cnf.xml");
	        factory=cfg.buildSessionFactory();
		}
		return factory;
	}

}
