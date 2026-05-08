package com.tp.eventportal.service;

import com.tp.eventportal.dao.EventDao;
import com.tp.eventportal.model.Event;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class EventService {

    private final EventDao eventDao;

    public EventService(EventDao eventDao) {
        this.eventDao = eventDao;
    }

    public void addEvent(Event event) {
        eventDao.save(event);
    }

    public List<Event> getAllEvents() {
        return eventDao.findAll();
    }

    public List<Event> searchEvents(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return eventDao.findAll();
        }

        return eventDao.search(keyword.trim());
    }
}