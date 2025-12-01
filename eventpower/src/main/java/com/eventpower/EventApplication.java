package com.eventpower;

import com.eventpower.service.EventService;
import javafx.application.Application;
import javafx.application.HostServices;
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
    }

    @Override
    public void start(Stage stage) {
        applicationContext.publishEvent(new StageReadyEvent(stage, getHostServices()));
    }

    @Override
    public void stop() {
        applicationContext.close();
        Platform.exit();
    }

    static class StageReadyEvent extends ApplicationEvent {
        private final HostServices hostServices;

        public StageReadyEvent(Stage stage, HostServices hostServices) {
            super(stage);
            this.hostServices = hostServices;
        }

        public Stage getStage() {
            return ((Stage) getSource());
        }

        public HostServices getHostServices() {
            return hostServices;
        }
    }
}