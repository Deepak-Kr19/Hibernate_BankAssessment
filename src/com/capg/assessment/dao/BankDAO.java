package com.capg.assessment.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.AnnotationConfiguration;

import com.capg.assessment.bean.BankBean;

public class BankDAO {

    private static SessionFactory sf =
            new AnnotationConfiguration().configure().buildSessionFactory();

    public void createAccount(BankBean bean) {

        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();

        session.save(bean);

        tx.commit();
        session.close();
    }

    public BankBean showAccount(int accNo) {

        Session session = sf.openSession();
        BankBean bean = (BankBean) session.get(BankBean.class, accNo);
        session.close();

        return bean;
    }

    public void updateAccount(BankBean bean) {

        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();

        session.update(bean);

        tx.commit();
        session.close();
    }
}
