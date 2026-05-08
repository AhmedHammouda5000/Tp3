package com.tp.eventportal.dao;

import com.tp.eventportal.model.User;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

@Repository
public class UserDao {

    private final SessionFactory sessionFactory;

    public UserDao(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public void save(User user) {
        currentSession().persist(user);
    }

    public User findById(Long id) {
        return currentSession().get(User.class, id);
    }

    public User findByEmail(String email) {
        return currentSession()
                .createQuery("FROM User u WHERE u.email = :email", User.class)
                .setParameter("email", email)
                .uniqueResult();
    }

    public boolean existsByEmail(String email) {
        return findByEmail(email) != null;
    }

    private Session currentSession() {
        return sessionFactory.getCurrentSession();
    }
}