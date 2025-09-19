package com.example.service;

import com.example.dao.UserDao;
import com.example.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Service layer for managing users.
 */
@Service
@Transactional
public class UserService {
    @Autowired
    private UserDao userDao;

    /**
     * Saves a user via the DAO layer.
     * @param user the user to save
     */
    public void saveUser(User user) {
        userDao.saveUser(user);
    }

    /**
     * Retrieves all users via the DAO layer.
     * @return list of all users
     */
    public List<User> getAllUsers() {
        return userDao.getAllUsers();
    }
}