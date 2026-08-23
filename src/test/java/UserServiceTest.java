package com.hospitalmanagement.smartcare;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
public class UserServiceTest {

    @Autowired
    private UserService userService;

    @Test
    public void testGetUser() {
        // උදාහරණයක් ලෙස ID 1 ඇති පරිශීලකයා පරීක්ෂා කිරීම
        User user = userService.getUserById(1L);
        assertNotNull(user);
    }
}