package com.hibernate.StudentManagement;
import com.hibernate.College;
import org.hibernate.SessionFactory;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class StudentService implements Runnable {
    private SessionFactory factory;
    private String name;
    private int collegeId;

    public StudentService(SessionFactory factory, String name, int collegeId) {
        this.factory = factory;
        this.name = name;
        this.collegeId = collegeId;
    }

    @Override
    public void run() {
        Transaction tx = null;
        try(Session session = factory.openSession()){
            tx = session.beginTransaction();
            College college = session.find(College.class, collegeId);
            if(college == null){
                throw  new RuntimeException("College not found! ");
            }
            Student student = new Student(name);
            student.setCollege(college);
            session.persist(student);
            tx.commit();
            System.out.println(Thread.currentThread().getName() + "Saved " + name);
        }catch (Exception e){
            if(tx != null && tx.isActive()){
                tx.rollback();
            }
            System.out.println(e.getMessage());
        }

    }
}
