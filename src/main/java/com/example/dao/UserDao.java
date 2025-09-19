package com.example.dao;

import com.example.model.User;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Data Access Object for User entity.
 */
@Repository
public class UserDao {
    @Autowired
    private SessionFactory sessionFactory;

    /**
     * Saves a user to the database.
     * @param user the user to save
     */
    public void saveUser(User user) {
        Session session = sessionFactory.getCurrentSession();
        session.save(user);
    }

    /**
     * Retrieves all users from the database.
     * @return list of all users
     */
    @SuppressWarnings("unchecked")
    public List<User> getAllUsers() {
        Session session = sessionFactory.getCurrentSession();
        return session.createQuery("from User").list();
    }
}