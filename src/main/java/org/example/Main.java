package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Alien a = new Alien();
        a.setId(102);
        a.setName("Alien1");
        a.setPoints(110);
        Configuration configuration = new Configuration();
        configuration.addAnnotatedClass(org.example.Alien.class);
        configuration.configure("hibernate.cfg.xml");
        SessionFactory sessionFactory = configuration.buildSessionFactory();
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();
        session.persist(a);
        Alien a1 = session.get(Alien.class, 101);
//        Alien a2 = session.byId(Alien.class).getReference(101);
//        Alien a3 = session.byId(Alien.class).load(101);
        transaction.commit();
    }
}