package com.eventpower.controller;

import com.eventpower.dto.ChargerDTO;
import com.eventpower.dto.EventDTO;
import com.eventpower.view.ChargerView;
import com.eventpower.view.EventView;
import com.eventpower.view.MainView;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Presenter {
    private Stage stage;
    private Scene scene;
    private final MainView mainView;
    private final EventView eventView;
    private final ChargerView chargerView;

    public Presenter(Stage stage, MainView mainView, EventView eventView, ChargerView chargerView) {
        this.stage = stage;
        this.mainView = mainView;
        this.eventView = eventView;
        this.chargerView = chargerView;

        this.scene = new Scene(mainView.getMainView(), 1500, 750);

        setupCallbacks();
    }

    private void setupCallbacks() {
        mainView.setOnEventSelected(this::showEventView);

        eventView.setOnBackButton(this::showMainView);
        eventView.setOnSearchChargers(this::showChargerView);

        chargerView.setOnBackButton(() -> showEventView(eventView.getCurrentEvent()));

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

    public void showChargerView() {
        chargerView.setEvent(eventView.getCurrentEvent());
        scene.setRoot(chargerView.getChargerView());
    }
}