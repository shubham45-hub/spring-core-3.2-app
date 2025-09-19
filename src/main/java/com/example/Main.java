package com.example;

import com.example.model.User;
import com.example.service.UserService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Main class to run the Spring Core application.
 */
public class Main {
    public static void main(String[] args) {
        // Initialize Spring context
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(com.example.config.AppConfig.class);

        // Get UserService bean
        UserService userService = context.getBean(UserService.class);

        // Add a user
        User user = new User(System.currentTimeMillis(), "John Doe", "john@example.com");
        userService.saveUser(user);

        // List all users
        System.out.println("Users:");
        for (User u : userService.getAllUsers()) {
            System.out.println(u.getName() + " - " + u.getEmail());
        }

        // Close context
        context.close();
    }
}