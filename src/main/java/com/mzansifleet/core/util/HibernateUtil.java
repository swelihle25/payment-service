package com.mzansifleet.core.util;

import com.mzansifleet.core.dao.entity.Account;
import com.mzansifleet.core.dao.entity.Member;
import com.mzansifleet.core.dao.entity.PaymentEntity;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

/**
 * This class is responsible for creating/building the SessionFactory,
 * which is normally managed by Spring ORM if using Spring ORM.
 */
public class HibernateUtil {

    private static final SessionFactory sessionFactory;

    static {
        try {
            sessionFactory = new Configuration()
                    .configure("hibernate.cfg.xml") // your Hibernate config
                    .addAnnotatedClass(Member.class) // register entity classes
                    .addAnnotatedClass(Account.class)
                    .addAnnotatedClass(PaymentEntity.class)
                    // Programmatically set JDBC connection properties, overrides any missing connection properties from hibernate.cfg.xml
                    .setProperty("hibernate.connection.url", System.getenv("SPRING_DATASOURCE_URL"))
                    .setProperty("hibernate.connection.username", System.getenv("SPRING_DATASOURCE_USERNAME"))
                    .setProperty("hibernate.connection.password", System.getenv("SPRING_DATASOURCE_PASSWORD"))
                    .buildSessionFactory();
        } catch (Throwable ex) {
            throw new ExceptionInInitializerError(ex);
        }
    }

    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }
}
