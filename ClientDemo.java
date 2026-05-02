package com.klu.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;



public class ClientDemo
{
    public static void main(String[] args)
    {
        SessionFactory sf = new Configuration().configure().buildSessionFactory();
        Session s = sf.openSession();
        Transaction tx = s.beginTransaction();
        Hospital h = new Hospital();

        h.setName("Apollo");
        h.setDescription("24/7 available");
        h.setDate("02-05-2026");
        h.setStatus("open");
        s.persist(h);
        tx.commit();

        
        System.out.println("Name: " + h.getName());
        System.out.println("Description: " + h.getDescription());
        System.out.println("Date: " + h.getDate());
        System.out.println("Status: " + h.getStatus());

      
        s.close();
        sf.close();
        
    }
}