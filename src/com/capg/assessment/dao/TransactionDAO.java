package com.capg.assessment.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.AnnotationConfiguration;

import com.capg.assessment.bean.TransactionBean;

public class TransactionDAO {

    private static SessionFactory sf =
            new AnnotationConfiguration().configure().buildSessionFactory();

    public void saveTransaction(TransactionBean bean) {

        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();

        session.save(bean);

        tx.commit();
        session.close();
    }

    public List<TransactionBean> getTransactions(int accNo) {

        Session session = sf.openSession();

        List<TransactionBean> list = session
                .createQuery("from TransactionBean where accountNumber=:acc")
                .setParameter("acc", accNo)
                .list();

        session.close();

        return list;
    }
}
