package com.klef.fsad.exam;

import java.util.Date;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        // ================= INSERT OPERATION =================
        
       /* Inventory inv = new Inventory("Laptop","Dell Laptop","Available", new Date());
        session.persist(inv);
        System.out.println("Record Inserted Successfully");*/

        // ====================================================


        // ================= DELETE OPERATION =================
        
        
        int id = 4;   // give the id you want to delete
        
        Inventory obj = session.get(Inventory.class, id);

        if(obj != null)
        {
            session.remove(obj);
            System.out.println("Record Deleted Successfully");
        }
        else
        {
            System.out.println("Record Not Found");
        }
        

        // ====================================================

        tx.commit();

        session.close();
        sf.close();
    }
}