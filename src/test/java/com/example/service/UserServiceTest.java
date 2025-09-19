package com.example.service;

import com.example.config.AppConfig;
import com.example.model.User;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

/**
 * Unit tests for UserService.
 */
@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(classes = com.example.config.AppConfig.class)
public class UserServiceTest {

    @Autowired
    private UserService userService;

    @Test
    public void testSaveAndGetUsers() {
        User user = new User(System.currentTimeMillis(), "Test User", "test@example.com");
        userService.saveUser(user);

        List<User> users = userService.getAllUsers();
        assertNotNull(users);
        assertEquals(1, users.size());
        assertEquals("Test User", users.get(0).getName());
    }
}