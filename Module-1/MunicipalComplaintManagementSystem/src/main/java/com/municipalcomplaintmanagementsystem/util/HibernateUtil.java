package com.municipalcomplaintmanagementsystem.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import com.municipalcomplaintmanagementsystem.entity.Citizen;
import com.municipalcomplaintmanagementsystem.entity.Complaint;
import com.municipalcomplaintmanagementsystem.entity.Department;

public class HibernateUtil {

    private static SessionFactory sessionFactory;

    private HibernateUtil() {
    }

    public static SessionFactory getSessionFactory() {
        if (sessionFactory == null) {
            try {
                Configuration configuration = new Configuration();
                configuration.configure("hibernate.cfg.xml");

                configuration.addAnnotatedClass(Citizen.class);
                configuration.addAnnotatedClass(Complaint.class);
                configuration.addAnnotatedClass(Department.class);

                sessionFactory = configuration.buildSessionFactory();
            } catch (Exception e) {
                System.err.println("Failed to create SessionFactory: " + e.getMessage());
                e.printStackTrace();
                throw new ExceptionInInitializerError(e);
            }
        }
        return sessionFactory;
    }

    public static void shutdown() {
        if (sessionFactory != null && !sessionFactory.isClosed()) {
            sessionFactory.close();
        }
    }
}
