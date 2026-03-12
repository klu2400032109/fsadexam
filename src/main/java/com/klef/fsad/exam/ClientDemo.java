package com.klef.fsad.exam;

import java.util.Date;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        // INSERT
        Transaction tx1 = session.beginTransaction();

        Transport t = new Transport();
        t.setName("Bus");
        t.setStatus("Available");
        t.setDate(new Date());

        session.save(t);
        tx1.commit();
        System.out.println("Record Inserted Successfully");

        // UPDATE
        Transaction tx2 = session.beginTransaction();

        Query<?> updateQuery = session.createQuery("update Transport set status=:st where id=:id");
        updateQuery.setParameter("st", "Not Available");
        updateQuery.setParameter("id", 1);

        int updated = updateQuery.executeUpdate();
        tx2.commit();
        System.out.println("Updated Rows: " + updated);

        // VIEW
        Transaction tx3 = session.beginTransaction();

        Query<Transport> viewQuery = session.createQuery(
                "from Transport t where t.status=:statusValue", Transport.class);
        viewQuery.setParameter("statusValue", "Not Available");

        List<Transport> list = viewQuery.list();

        for (Transport tr : list) {
            System.out.println(tr.getId() + " " + tr.getName() + " " + tr.getStatus() + " " + tr.getDate());
        }

        tx3.commit();

        // DELETE
        Transaction tx4 = session.beginTransaction();

        Query<?> deleteQuery = session.createQuery("delete from Transport where id=:id");
        deleteQuery.setParameter("id", 1);

        int deleted = deleteQuery.executeUpdate();
        tx4.commit();
        System.out.println("Deleted Rows: " + deleted);

        session.close();
        sf.close();
    }
}