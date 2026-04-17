package com.akhila.studentmanagement;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {
    private static SessionFactory factory;

    public static SessionFactory getSessionFactory() {
        try {
            if (factory == null) {
                factory = new Configuration().configure().buildSessionFactory();
            }
        } catch (Exception e) {
            System.out.println("SessionFactory Error: " + e.getMessage());
        }
        return factory;
    }
}