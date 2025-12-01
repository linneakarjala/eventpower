package com.eventpower;

import com.eventpower.service.EventService;
import javafx.application.Application;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class EventpowerApplication {

    public static void main(String[] args) {
        Application.launch(EventApplication.class, args);
    }
}