package com.jai;

import com.jai.entity.Books;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.awt.*;
import java.awt.print.Book;

/*
jdbc:<database>://<host>:<port>/<database_name>
 */
public class Main {
    public static void main(String[] args) {
        Books books = new Books(420 , "monk who sold his ferrari" , "robin sharma" , 12);
        Configuration configuration = new Configuration();
        configuration.addAnnotatedClass(com.jai.entity.Books.class);
        configuration.configure();
        SessionFactory sessionFactory = configuration.buildSessionFactory();
        Session session = sessionFactory.openSession();
        Books books2 = session.find(com.jai.entity.Books.class , 420);
        System.out.println(books2.getAuthor());
    }
}