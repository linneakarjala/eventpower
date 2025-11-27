package com.eventpower;

import com.eventpower.service.EventService;
import javafx.application.Application;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class EventpowerApplication {

    public static void main(String[] args) {
        // Start Spring Boot
        ConfigurableApplicationContext context = SpringApplication.run(EventpowerApplication.class, args);

        EventService eventService = context.getBean(EventService.class);

        System.out.println("Testing API Client");
        var events = eventService.fetchEventsFromTicketmaster("Helsinki");
        System.out.println("Fetched " + events.size() + " events from Ticketmaster");

        // Launch JavaFX
        Application.launch(EventApplication.class, args);
    }
}