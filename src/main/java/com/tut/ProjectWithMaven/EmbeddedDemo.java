package com.tut.ProjectWithMaven;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class EmbeddedDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Configuration cfg = new Configuration();
        
        cfg.configure();
        
        SessionFactory factory  = cfg.buildSessionFactory();
        Session session = factory.openSession();
        
        
        Certificate certi = new Certificate();
        
        certi.setCourse("Java Fulll Stack");
        certi.setDuration("6 Months");
        
        Student s = new Student();
        
        s.setId(110);
         s.setName("Hiraku");
         s.setCity("Morroco");   
         s.setCerti(certi);
         
          Transaction t =  session.beginTransaction();
          
          session.persist(s);
          
          t.commit();
          
          
         
         
	}

}
