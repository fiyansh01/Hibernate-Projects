package com.hibernate.StudentManagement;

import org.hibernate.SessionFactory;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.io.FileWriter;
import java.util.List;

public class StudentService implements Runnable {

    private SessionFactory factory;
    private String name;
    private int collegeId;
    private boolean export;

    public StudentService(SessionFactory factory, String name, int collegeId) {
        this.factory = factory;
        this.name = name;
        this.collegeId = collegeId;
        this.export = false;
    }

    public StudentService(SessionFactory factory) {
        this.factory = factory;
        this.export = true;
    }

    @Override
    public void run() {

        try (Session session = factory.openSession()) {
            if (export) {
                List<Student> students =
                        session.createQuery("FROM Student", Student.class)
                                .getResultList();
                try (FileWriter writer = new FileWriter("students.csv")) {
                    writer.write("ID,Name");
                    for (Student s : students) {
                        writer.write(s.getId() + "," + s.getName() + "\n");
                    }
                    System.out.println("CSV Export Successful!");
                }
            } else {

                Transaction tx = session.beginTransaction();
                College college = session.find(College.class, collegeId);
                if (college == null) {
                    tx.rollback();
                    System.out.println("College not found!");
                    return;
                }
                Student student = new Student(name);
                student.setCollege(college);
                session.persist(student);
                tx.commit();

                System.out.println(
                        Thread.currentThread().getName()
                                + " Saved " + name
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}