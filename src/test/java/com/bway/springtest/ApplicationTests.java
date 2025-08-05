package com.bway.springtest;  // Ensure this matches your test package

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import com.bway.springtest.Application;

@SpringBootTest(classes = Application.class)  // Explicitly specify the main application class
public class ApplicationTests {

    @Test
    void contextLoads() {
    }
}
