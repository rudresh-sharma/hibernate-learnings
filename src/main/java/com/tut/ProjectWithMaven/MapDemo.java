package com.tut.ProjectWithMaven;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class MapDemo {

	// Drops and recreates the whole schema via plain JDBC so leftover
	// tables/constraints from earlier runs never conflict with Hibernate's
	// hbm2ddl.auto=create step. This avoids the FK-order drop problems
	// that happen when dropping individual tables.
	private static void resetDatabase() throws Exception {
		String url = "jdbc:mysql://localhost:3306/";
		String user = "root";
		String password = "Rudresh@2005";

		Class.forName("com.mysql.cj.jdbc.Driver");
		try (Connection conn = DriverManager.getConnection(url, user, password);
				Statement stmt = conn.createStatement()) {
			stmt.executeUpdate("DROP DATABASE IF EXISTS myhiber");
			stmt.executeUpdate("CREATE DATABASE myhiber");
			System.out.println("Database reset complete.");
		}
	}

	public static void main(String[] args) throws Exception {

		resetDatabase();

Configuration cfg = new Configuration();
        
        cfg.configure();
        
        SessionFactory factory  = cfg.buildSessionFactory();
        Session session = factory.openSession();
        
        Transaction t =  session.beginTransaction();
        
        
        Questions q1 = new Questions();
        
        q1.setQuestionId(1);
        q1.setQuestion("What is Java");
        
        // 
        
        Answer answer1 = new Answer();
        
        answer1.setAnswerId(1);
        answer1.setAnswer("Java is Programming language");
        answer1.setQuestion(q1);
        
        
        Answer answer2 = new Answer();
        
        answer2.setAnswerId(2);
        answer2.setAnswer("Java is developed by james gosling");
        answer2.setQuestion(q1);
        
        
        Answer answer3 = new Answer();
        
        answer3.setAnswerId(3);
        answer3.setAnswer("Java is developed by james gosling");
        answer3.setQuestion(q1);
        
        
        List<Answer> answer = new ArrayList<Answer>();
        
        answer.add(answer1);
        answer.add(answer2);
        answer.add(answer3);
        
        
        q1.setAnswer(answer);
        
//        Questions q2 = new Questions();
//        
//        q2.setQuestionId(2);
//        q2.setQuestion("What is COllections Framework");
//        
//        
//        // 
//        
//        Answer answer2 = new Answer();
//        
//        answer2.setAnswerId(2);
//        answer2.setAnswer("API to work with objects");
//        answer2.setQuestion(q2);
        
//      

        session.persist(q1);
//        session.persist(answer1);
      
        
        
        t.commit();
        session.close();
        factory.close();
	}
}