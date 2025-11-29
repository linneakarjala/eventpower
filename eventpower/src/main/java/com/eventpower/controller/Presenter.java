package com.eventpower.controller;

import com.eventpower.dto.EventDTO;
import com.eventpower.view.EventView;
import com.eventpower.view.MainView;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Presenter {
    private Stage stage;
    private Scene scene;
    private final MainView mainView;
    private final EventView eventView;

    public Presenter(Stage stage, MainView mainView, EventView eventView) {
        this.stage = stage;
        this.mainView = mainView;
        this.eventView = eventView;

        this.scene = new Scene(mainView.getMainView(), 800, 600);

        setupCallbacks();
    }

    private void setupCallbacks() {
        mainView.setOnEventSelected(this::showEventView);

        eventView.setOnBackButton(this::showMainView);

    }

    public void initialize() {
        stage.setScene(scene);
        showMainView();
    }

    public void showMainView() {
        scene.setRoot(mainView.getMainView());
    }

    public void showEventView(EventDTO event) {
        eventView.setEvent(event);
        scene.setRoot(eventView.getEventView());
    }
}