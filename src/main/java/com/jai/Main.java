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
        Books books = new Books(13 , "5 am club" , "robin sharma" , 6);
        Configuration configuration = new Configuration();
        configuration.configure();
        configuration.addAnnotatedClass(com.jai.entity.Books.class);
        SessionFactory sessionFactory = configuration.buildSessionFactory();
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();
        session.persist(books);
        transaction.commit();
        System.out.println(books);
    }
}