package com.jai;

import com.jai.entity.Books;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.awt.*;
import java.awt.print.Book;


public class Main {
    public static void main(String[] args) {
        Books books = new Books(901 , "java" , "jai arora" , 56);
        Configuration configuration = new Configuration();
        configuration.addAnnotatedClass(com.jai.entity.Books.class);
        configuration.configure();
        SessionFactory sessionFactory = configuration.buildSessionFactory();
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();
        session.persist(books);
        transaction.commit();
        session.close();
    }
}