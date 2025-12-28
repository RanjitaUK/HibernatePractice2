package com.hybernate.project.ThirdHybernate;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        System.out.println("Hello World!");
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the user name, course, and the location");
        Intern intern = new Intern(sc.next(),sc.next(),sc.next());
        
        //Loading Hibernate framework to interact with the database
        
        Configuration configuration = new Configuration();
        configuration.configure("hibernate.cfg.xml");
        
        SessionFactory sessionFactory = configuration.buildSessionFactory();
        
        Session session = sessionFactory.openSession();
        
        Transaction transaction = session.beginTransaction();
        
        int id = 2;
        Intern intern_removed = session.get(Intern.class,id);
        
        if(intern_removed != null) {
        	session.delete(intern_removed.getName(),intern_removed);
        } else {
        	System.out.println("No intern found with specified id.");
        }
        transaction.commit();
        
        sessionFactory.close();
        session.close();
        
        
        
    }
}
