package com.tp.eventportal.service;

import com.tp.eventportal.dao.UserDao;
import com.tp.eventportal.model.User;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class UserService {

    private final UserDao userDao;

    public UserService(UserDao userDao) {
        this.userDao = userDao;
    }

    public boolean register(User user) {
        if (userDao.existsByEmail(user.getEmail())) {
            return false;
        }

        userDao.save(user);
        return true;
    }
    public User findById(Long id) {
        return userDao.findById(id);
    }
    public User login(String email, String password) {
        User user = userDao.findByEmail(email);

        if (user == null) {
            return null;
        }

        if (!user.getPassword().equals(password)) {
            return null;
        }

        return user;
    }

    public boolean emailExists(String email) {
        return userDao.existsByEmail(email);
    }
}