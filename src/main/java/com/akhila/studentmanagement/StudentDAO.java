package com.akhila.studentmanagement;


import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class StudentDAO {

    public void addStudent(Student student) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.save(student);
            tx.commit();
        } catch (Exception e) {
            System.out.println("Error adding student: " + e.getMessage());
            if (tx != null) tx.rollback();
        }
    }

    public List<Student> getAllStudents() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Student", Student.class).list();
        }
    }

    public void updateStudentScore(int id, double score) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Query<?> q = session.createQuery("update Student set score = :score where id = :id");
            q.setParameter("score", score);
            q.setParameter("id", id);
            q.executeUpdate();
            tx.commit();
        } catch (Exception e) {
            System.out.println("Update Error: " + e.getMessage());
            if (tx != null) tx.rollback();
        }
    }

    public void deleteStudent(int id) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Query<?> q = session.createQuery("delete from Student where id = :id");
            q.setParameter("id", id);
            q.executeUpdate();
            tx.commit();
        } catch (Exception e) {
            System.out.println("Delete Error: " + e.getMessage());
            if (tx != null) tx.rollback();
        }
    }

    public List<Student> searchStudents(String name, String city, Integer minAge, Integer maxAge) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            String hql = "from Student where 1=1";

            if (name != null) hql += " and name like :name";
            if (city != null) hql += " and city = :city";
            if (minAge != null) hql += " and age >= :minAge";
            if (maxAge != null) hql += " and age <= :maxAge";

            Query<Student> q = session.createQuery(hql, Student.class);

            if (name != null) q.setParameter("name", "%" + name + "%");
            if (city != null) q.setParameter("city", city);
            if (minAge != null) q.setParameter("minAge", minAge);
            if (maxAge != null) q.setParameter("maxAge", maxAge);

            return q.list();
        }
    }

    public List<Student> sortStudents(String field, String order) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "from Student order by " + field + " " + order;
            return session.createQuery(hql, Student.class).list();
        }
    }
}