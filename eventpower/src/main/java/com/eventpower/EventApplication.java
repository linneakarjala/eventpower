package com.eventpower;

import com.eventpower.service.EventService;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.stage.Stage;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ApplicationEvent;
import org.springframework.context.ConfigurableApplicationContext;

public class EventApplication extends Application {
    private ConfigurableApplicationContext applicationContext;

    @Override
    public void init() {
        applicationContext = new SpringApplicationBuilder(EventpowerApplication.class)
                .run(getParameters().getRaw().toArray(new String[0]));

        // Test the service
        EventService eventService = applicationContext.getBean(EventService.class);
        System.out.println("Testing API Client");
        var events = eventService.fetchEventsFromTicketmaster("Helsinki");
        System.out.println("Fetched " + events.size() + " events from Ticketmaster");
    }

    @Override
    public void start(Stage stage) {
        applicationContext.publishEvent(new StageReadyEvent(stage));
    }

    @Override
    public void stop() {
        applicationContext.close();
        Platform.exit();
    }

    static class StageReadyEvent extends ApplicationEvent {
        public StageReadyEvent(Stage stage) {
            super(stage);
        }

        public Stage getStage() {
            return ((Stage) getSource());
        }
    }
}