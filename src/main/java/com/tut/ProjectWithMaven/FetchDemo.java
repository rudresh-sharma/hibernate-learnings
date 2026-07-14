package com.tut.ProjectWithMaven;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class FetchDemo {
	public static void main(String[] args) {
		
		
			Configuration cfg = new Configuration();
	        
	        cfg.configure();
	        
	        SessionFactory factory  = cfg.buildSessionFactory();
	        Session session = factory.openSession();
	        
	        
	        // get 
	        
//	        Student s =  session.get(Student.class, 111);
	       Student s =  session.get(Student.class, 111);
	        
	       Address a = session.get(Address.class, 1);
	       
//	       System.out.println(a);
//	       System.out.println(s);
	        session.close();
	        factory.close();
	        
	        
	}
}
