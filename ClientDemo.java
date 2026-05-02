package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Session session = HibernateUtil.getSessionFactory().openSession();

        Transaction tx1 = session.beginTransaction();

        Service s1 = new Service("Internet Service", new Date(), "Active", "High speed internet");
        Service s2 = new Service("Cleaning Service", new Date(), "Pending", "House cleaning");

        session.save(s1);
        session.save(s2);

        tx1.commit();
        System.out.println("Inserted!");

        Transaction tx2 = session.beginTransaction();

        String hql = "UPDATE Service SET name = :name, status = :status WHERE id = :id";
        Query query = session.createQuery(hql);
        query.setParameter("name", "Updated Service");
        query.setParameter("status", "Completed");
        query.setParameter("id", 1);

        int rows = query.executeUpdate();
        tx2.commit();

        System.out.println(rows + " Updated!");

        session.close();
    }
}
