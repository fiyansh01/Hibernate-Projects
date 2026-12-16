package com.hibernate.StudentManagement;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

class StudentMain {
    public static void main(String[] args) throws InterruptedException{
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        SessionFactory factory = cfg.buildSessionFactory();

        Thread t1 = new Thread(new StudentService(factory, "Thor", 1));
        Thread t2 = new Thread(new StudentService(factory, "Hulk", 1));
        Thread t3 = new Thread(new StudentService(factory, "Loki", 1));

        t1.start();
        t2.start();
        t3.start();

        t1.join();
        t2.join();
        t3.join();
    }
}