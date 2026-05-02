package com.klef.fsad.end.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();

        Session session = factory.openSession();

        // ================= INSERT =================
        session.beginTransaction();

        Department dept = new Department(
                "ECE",
                "Electronics Department",
                new Date(),
                "ACTIVE"
        );

        session.save(dept);
        session.getTransaction().commit();

        System.out.println("Inserted Successfully with ID: " + dept.getId());

        // ================= DELETE (DIFFERENT RECORD) =================
        session.beginTransaction();

        int deleteId = 1;  // change this ID manually

        Department d = session.get(Department.class, deleteId);

        if (d != null) 
        {
            session.delete(d);
            System.out.println("Deleted Department with ID: " + deleteId);
        } 
        else 
        {
            System.out.println("No Department Found with ID: " + deleteId);
        }

        session.getTransaction().commit();

        session.close();
        factory.close();
    }
}