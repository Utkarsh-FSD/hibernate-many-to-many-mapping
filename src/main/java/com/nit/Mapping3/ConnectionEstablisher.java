package com.nit.Mapping3;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class ConnectionEstablisher {

    private static SessionFactory sessionFactory;

    public static SessionFactory getConnection() {
        if (sessionFactory == null) {
            Configuration configuration = new Configuration();
            configuration.configure("hibernate-cnf.xml");
            sessionFactory = configuration.buildSessionFactory();
        }
        return sessionFactory;
    }
}
