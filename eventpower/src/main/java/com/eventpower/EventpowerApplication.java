package com.eventpower;

import javafx.application.Application;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EventpowerApplication {

    public static void main(String[] args) {
        Application.launch(EventApplication.class, args);
    }

}