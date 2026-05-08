package com.tp.eventportal.dao;

import com.tp.eventportal.model.Event;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class EventDao {

    private final SessionFactory sessionFactory;

    public EventDao(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public void save(Event event) {
        currentSession().persist(event);
    }

    public List<Event> findAll() {
        return currentSession()
                .createQuery("FROM Event e ORDER BY e.eventDate ASC", Event.class)
                .getResultList();
    }

    public List<Event> search(String keyword) {
        String searchKeyword = "%" + keyword.toLowerCase() + "%";

        return currentSession()
                .createQuery("""
                        FROM Event e
                        WHERE LOWER(e.titleFr) LIKE :keyword
                           OR LOWER(e.titleEn) LIKE :keyword
                           OR LOWER(e.titleAr) LIKE :keyword
                           OR LOWER(e.descriptionFr) LIKE :keyword
                           OR LOWER(e.descriptionEn) LIKE :keyword
                           OR LOWER(e.descriptionAr) LIKE :keyword
                           OR LOWER(e.category) LIKE :keyword
                           OR LOWER(e.location) LIKE :keyword
                        ORDER BY e.eventDate ASC
                        """, Event.class)
                .setParameter("keyword", searchKeyword)
                .getResultList();
    }

    private Session currentSession() {
        return sessionFactory.getCurrentSession();
    }
}