package com.tut.ProjectWithMaven;

import org.hibernate.cfg.Configuration;

import jakarta.transaction.Transaction;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Date;

import org.hibernate.Session;
import org.hibernate.SessionFactory;   // ✅ correct one
/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args ) throws IOException
    {
        System.out.println( "Project started...." );
        
        Configuration cfg = new Configuration();
        
        cfg.configure();
        
        SessionFactory factory  = cfg.buildSessionFactory();
        
        
        Student s = new Student();
        
       s.setId(111);
        s.setName("Rudresh");
        s.setCity("Mumbai");        
        
        
        Address a = new Address();
        
        a.setStreet("Ayodhya Bypass road");
        a.setCity("Bhopal");
        a.setOpen(true);
        a.setAddedDate(new Date());
        a.setX(9432.342);
        
//        FileInputStream fis = new FileInputStream("src/main/resources/av.jpg");
//        byte[] data = new byte[fis.available()];
//        
//        fis.read();
//        a.setImage(data);
        Session session = factory.openSession();
        
        org.hibernate.Transaction t =  session.beginTransaction();
        
        session.persist(a);
        session.persist(s);
        t.commit();
         
        System.out.println(a);
        
        System.out.println(factory);
        
        
        session.close();
    }
}
