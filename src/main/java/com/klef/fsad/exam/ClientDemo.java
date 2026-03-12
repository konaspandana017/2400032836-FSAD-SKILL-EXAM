package com.klef.fsad.exam;

import java.util.Date;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        // INSERT RECORD
        session.beginTransaction();

        Course c = new Course("Java", "Java Programming Course", new Date(), "Active");
        session.save(c);

        session.getTransaction().commit();

        System.out.println("Course inserted successfully");

        // VIEW RECORD BY ID
        Course course = session.get(Course.class, 1);

        if (course != null) 
        {
            System.out.println("Course Found:");
            System.out.println(course);
        } 
        else 
        {
            System.out.println("Course not found");
        }

        session.close();
        sf.close();
    }
}